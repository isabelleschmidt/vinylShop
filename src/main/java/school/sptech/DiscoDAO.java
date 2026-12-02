
package school.sptech;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import java.util.List;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.core.simple.SimpleJdbcInsert;
import java.util.HashMap;
import java.util.Map;

public class DiscoDAO {

    private JdbcTemplate jdbcTemplate;

    public DiscoDAO() {

        DriverManagerDataSource banco = new DriverManagerDataSource();

        banco.setDriverClassName("com.mysql.cj.jdbc.Driver");
        banco.setUrl("jdbc:mysql://localhost:3306/vinyl_shop");
        banco.setUsername(System.getenv("VINYL_DB_USER"));
        banco.setPassword(System.getenv("VINYL_DB_PASSWORD"));

        jdbcTemplate = new JdbcTemplate(banco);
    }
    public void cadastrarDisco(Disco disco) {

        String sql = "INSERT INTO disco " +
                "(titulo, artista, genero, ano, preco_locacao, disponivel) " +
                "VALUES (?, ?, ?, ?, ?, ?)";

        jdbcTemplate.update(
                sql,
                disco.getTitulo(),
                disco.getArtista(),
                disco.getGenero(),
                disco.getAno(),
                disco.getPrecoLocacao(),
                disco.getDisponivel()
        );
        System.out.println("Disco cadastrado com sucesso!");
    }
    public List<Disco> listarDiscos() {

        String sql = "SELECT disco.* FROM disco " +
                "LEFT JOIN disco_especial " +
                "ON disco.id = disco_especial.id_disco " +
                "WHERE disco_especial.id_disco IS NULL";

        List<Disco> discos = jdbcTemplate.query(
                sql,
                new BeanPropertyRowMapper<>(Disco.class)
        );

        List<DiscoEspecial> especiais = listarDiscosEspeciais();

        for (DiscoEspecial especial : especiais) {
            discos.add(especial);
        }

        return discos;
    }
    public List<Disco> buscarPorTitulo(String titulo) {

        String sql = "SELECT * FROM disco WHERE titulo LIKE ?";

        List<Disco> discos = jdbcTemplate.query(
                sql,
                new BeanPropertyRowMapper<>(Disco.class),
                "%" + titulo + "%"
        );

        return discos;
    }
    public List<Disco> buscarPorArtista(String artista) {

        String sql = "SELECT * FROM disco WHERE artista LIKE ?";

        List<Disco> discos = jdbcTemplate.query(
                sql,
                new BeanPropertyRowMapper<>(Disco.class),
                "%" + artista + "%"
        );

        return discos;
    }

    public void cadastrarDiscoEspecial(DiscoEspecial disco) {

        SimpleJdbcInsert insert = new SimpleJdbcInsert(jdbcTemplate);

        insert.withTableName("disco");
        insert.usingGeneratedKeyColumns("id");

        Map<String, Object> dados = new HashMap<>();

        dados.put("titulo", disco.getTitulo());
        dados.put("artista", disco.getArtista());
        dados.put("genero", disco.getGenero());
        dados.put("ano", disco.getAno());
        dados.put("preco_locacao", disco.getPrecoLocacao());
        dados.put("disponivel", disco.getDisponivel());

        Number chave = insert.executeAndReturnKey(dados);

        Integer idDisco = chave.intValue();

        String sql = "INSERT INTO disco_especial " +
                "(id_disco, edicao_limitada, numero_edicao, conteudo_extra) " +
                "VALUES (?, ?, ?, ?)";

        jdbcTemplate.update(
                sql,
                idDisco,
                disco.getEdicaoLimitada(),
                disco.getNumeroEdicao(),
                disco.getConteudoExtra()
        );

        disco.setId(idDisco);

        System.out.println("Disco especial cadastrado com sucesso!");
    }
    public List<DiscoEspecial> listarDiscosEspeciais() {

        String sql = "SELECT disco.*, " +
                "disco_especial.edicao_limitada, " +
                "disco_especial.numero_edicao, " +
                "disco_especial.conteudo_extra " +
                "FROM disco JOIN disco_especial " +
                "ON disco.id = disco_especial.id_disco";

        List<DiscoEspecial> discos = jdbcTemplate.query(
                sql,
                new BeanPropertyRowMapper<>(DiscoEspecial.class)
        );

        return discos;
    }
    public void alugarDisco(Integer id) {

        String sql = "UPDATE disco SET disponivel = false " +
                "WHERE id = ? AND disponivel = true";

        Integer alterados = jdbcTemplate.update(sql, id);

        if (alterados > 0) {
            System.out.println("Disco alugado com sucesso!");
        } else {
            System.out.println("Disco indisponível ou não encontrado.");
        }
    }
    public void devolverDisco(Integer id) {

        String sql = "UPDATE disco SET disponivel = true " +
                "WHERE id = ? AND disponivel = false";

        Integer alterados = jdbcTemplate.update(sql, id);

        if (alterados > 0) {
            System.out.println("Disco devolvido com sucesso!");
        } else {
            System.out.println("Disco não encontrado ou já disponível.");
        }
    }
}
