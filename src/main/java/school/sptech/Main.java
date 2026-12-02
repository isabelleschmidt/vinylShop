
package school.sptech;

import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner leitor = new Scanner(System.in);
        DiscoDAO discoDAO = new DiscoDAO();

        System.out.println("1 - Buscar por título");
        System.out.println("2 - Buscar por artista");

        Integer opcao = leitor.nextInt();
        leitor.nextLine();

        if (opcao == 1) {

            System.out.println("Digite o título:");
            String titulo = leitor.nextLine();

            List<Disco> discos = discoDAO.buscarPorTitulo(titulo);

            if (discos.isEmpty()) {
                System.out.println("Nenhum disco encontrado.");
            } else {
                for (Disco disco : discos) {
                    System.out.println(disco);
                }
            }

        } else if (opcao == 2) {

            System.out.println("Digite o artista:");
            String artista = leitor.nextLine();

            List<Disco> discos = discoDAO.buscarPorArtista(artista);

            if (discos.isEmpty()) {
                System.out.println("Nenhum disco encontrado.");
            } else {
                for (Disco disco : discos) {
                    System.out.println(disco);
                }
            }

        } else {
            System.out.println("Opção inválida.");
        }
    }
}
