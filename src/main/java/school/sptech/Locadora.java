
package school.sptech;

import java.util.ArrayList;
import java.util.List;

public class Locadora {

    private String nome;
    private List<Disco> discos;

    public Locadora(String nome) {
        this.nome = nome;
        this.discos = new ArrayList<>();
    }

    public void cadastrarDisco(Disco disco) {
        discos.add(disco);
        System.out.println("disco cadastrado com sucesso!");
    }

    public void listarDiscos() {

        if (discos.isEmpty()) {
            System.out.println("nenhum disco cadastrado.");
        } else {
            for (Disco disco : discos) {
                System.out.println(disco);
                System.out.println("----------------------");
            }
        }
    }

    public void buscarPorTitulo(String titulo) {

        Boolean encontrado = false;

        for (Disco disco : discos) {
            if (disco.getTitulo().equalsIgnoreCase(titulo)) {
                System.out.println(disco);
                encontrado = true;
            }
        }

        if (!encontrado) {
            System.out.println("disco não encontrado.");
        }
    }

    public void buscarPorArtista(String artista) {

        Boolean encontrado = false;

        for (Disco disco : discos) {
            if (disco.getArtista().equalsIgnoreCase(artista)) {
                System.out.println(disco);
                encontrado = true;
            }
        }

        if (!encontrado) {
            System.out.println("nenhum disco encontrado.");
        }
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public List<Disco> getDiscos() {
        return discos;
    }

    public void alugarDisco(Integer id) {

        for (Disco disco : discos) {

            if (disco.getId().equals(id)) {

                if (disco.getDisponivel()) {
                    disco.setDisponivel(false);
                    System.out.println("disco alugado com sucesso!");
                } else {
                    System.out.println("esse disco já está alugado.");
                }

                return;
            }
        }

        System.out.println("disco não encontrado.");
    }

    public void devolverDisco(Integer id) {

        for (Disco disco : discos) {

            if (disco.getId().equals(id)) {

                if (!disco.getDisponivel()) {
                    disco.setDisponivel(true);
                    System.out.println("disco devolvido com sucesso!");
                } else {
                    System.out.println("este disco já está disponível.");
                }

                return;
            }
        }

        System.out.println("disco não encontrado.");
    }

}
