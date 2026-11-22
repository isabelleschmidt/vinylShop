
package school.sptech;

import java.util.Scanner;

public class Menu {

    private Scanner leitor;
    private Locadora locadora;

    public Menu() {
        this.leitor = new Scanner(System.in);
        this.locadora = new Locadora("izzy's vinyl shop ");
    }

    public void exibirMenu() {

        Integer opcao = -1;

        while (opcao != 0) {

            System.out.println("\n---- izzy's vinyl shop  \uD834\uDD1E ໋ ---");
            System.out.println("1 - cadastrar disco");
            System.out.println("2 - cadastrar disco especial");
            System.out.println("3 - listar discos");
            System.out.println("4 - buscar por título");
            System.out.println("5 - buscar por artista");
            System.out.println("6 - alugar disco");
            System.out.println("7 - devolver disco");
            System.out.println("0 - sair");
            System.out.print("escolha uma opção: ");

            opcao = leitor.nextInt();
            leitor.nextLine();

            if (opcao == 1) {
                cadastrarDisco();
            } else if (opcao == 2) {
                cadastrarDiscoEspecial();
            } else if (opcao == 3) {
                locadora.listarDiscos();
            } else if (opcao == 4) {
                buscarPorTitulo();
            } else if (opcao == 5) {
                buscarPorArtista();
            } else if (opcao == 6) {
                alugarDisco();
            } else if (opcao == 7) {
                devolverDisco();
            } else if (opcao == 0) {
                System.out.println("encerrando o sistema...");
            } else {
                System.out.println("opção inválida!");
            }
        }
    }

    public void cadastrarDisco() {

        System.out.println("\n=== CADASTRAR DISCO ===");

        System.out.print("ID: ");
        Integer id = leitor.nextInt();
        leitor.nextLine();

        System.out.print("Título: ");
        String titulo = leitor.nextLine();

        System.out.print("Artista: ");
        String artista = leitor.nextLine();

        System.out.print("Gênero: ");
        String genero = leitor.nextLine();

        System.out.print("Ano: ");
        Integer ano = leitor.nextInt();

        System.out.print("Preço da locação: ");
        Double preco = leitor.nextDouble();
        leitor.nextLine();

        Disco disco = new Disco(
                id, titulo, artista, genero,
                ano, preco, true
        );

        locadora.cadastrarDisco(disco);
    }

    public void cadastrarDiscoEspecial() {

        System.out.println("\n=== CADASTRAR DISCO ESPECIAL ===");

        System.out.print("ID: ");
        Integer id = leitor.nextInt();
        leitor.nextLine();

        System.out.print("Título: ");
        String titulo = leitor.nextLine();

        System.out.print("Artista: ");
        String artista = leitor.nextLine();

        System.out.print("Gênero: ");
        String genero = leitor.nextLine();

        System.out.print("Ano: ");
        Integer ano = leitor.nextInt();

        System.out.print("Preço da locação: ");
        Double preco = leitor.nextDouble();

        System.out.print("Edição limitada? (true/false): ");
        Boolean edicaoLimitada = leitor.nextBoolean();

        System.out.print("Número da edição: ");
        Integer numeroEdicao = leitor.nextInt();
        leitor.nextLine();

        System.out.print("Conteúdo extra: ");
        String conteudoExtra = leitor.nextLine();

        DiscoEspecial disco = new DiscoEspecial(
                id, titulo, artista, genero,
                ano, preco, true, edicaoLimitada,
                numeroEdicao, conteudoExtra
        );

        locadora.cadastrarDisco(disco);
    }

    public void buscarPorTitulo() {

        System.out.print("Digite o título: ");
        String titulo = leitor.nextLine();

        locadora.buscarPorTitulo(titulo);
    }

    public void buscarPorArtista() {

        System.out.print("Digite o artista: ");
        String artista = leitor.nextLine();

        locadora.buscarPorArtista(artista);
    }

    public void alugarDisco() {

        System.out.print("Digite o ID do disco: ");
        Integer id = leitor.nextInt();
        leitor.nextLine();

        locadora.alugarDisco(id);
    }

    public void devolverDisco() {

        System.out.print("Digite o ID do disco: ");
        Integer id = leitor.nextInt();
        leitor.nextLine();

        locadora.devolverDisco(id);
    }
}
