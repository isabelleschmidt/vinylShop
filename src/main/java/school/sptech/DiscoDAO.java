
package school.sptech;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import java.util.List;
import org.springframework.jdbc.core.BeanPropertyRowMapper;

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

        String sql = "SELECT * FROM disco";

        List<Disco> discos = jdbcTemplate.query(
                sql,
                new BeanPropertyRowMapper<>(Disco.class)
        );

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
}
