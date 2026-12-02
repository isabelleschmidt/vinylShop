
package school.sptech;

import java.util.List;
import java.util.ArrayList;

public class Locadora {

    private String nome;
    private DiscoDAO discoDAO;

    public Locadora(String nome) {
        this.nome = nome;
        this.discoDAO = new DiscoDAO();
    }

    public void cadastrarDisco(Disco disco) {

        if (disco instanceof DiscoEspecial) {

            DiscoEspecial especial = (DiscoEspecial) disco;

            discoDAO.cadastrarDiscoEspecial(especial);

        } else {

            discoDAO.cadastrarDisco(disco);
        }
    }

    public List<Disco> listarDiscos() {
        return discoDAO.listarDiscos();
    }

    public List<Disco> buscarPorTitulo(String titulo) {

        List<Disco> encontrados = new ArrayList<>();

        for (Disco disco : listarDiscos()) {

            if (disco.getTitulo().toLowerCase()
                    .contains(titulo.toLowerCase())) {

                encontrados.add(disco);
            }
        }

        return encontrados;
    }

    public List<Disco> buscarPorArtista(String artista) {

        List<Disco> encontrados = new ArrayList<>();

        for (Disco disco : listarDiscos()) {

            if (disco.getArtista().toLowerCase()
                    .contains(artista.toLowerCase())) {

                encontrados.add(disco);
            }
        }

        return encontrados;
    }

    public void alugarDisco(Integer id) {
        discoDAO.alugarDisco(id);
    }

    public void devolverDisco(Integer id) {
        discoDAO.devolverDisco(id);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
}
