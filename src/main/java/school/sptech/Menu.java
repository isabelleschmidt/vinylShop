
package school.sptech;

import java.util.Scanner;
import java.util.List;

public class Menu {

    private Scanner leitor;
    private Locadora locadora;

    public Menu() {
        this.leitor = new Scanner(System.in);
        this.locadora = new Locadora("Vinyl Shop");
    }

    public void iniciar() {

        Integer opcao = -1;

        while (opcao != 0) {

            System.out.println("""
                    
                    ================================
                              VINYL SHOP
                           Locadora de Discos
                    ================================
                    1 - Cadastrar disco comum
                    2 - Cadastrar disco especial
                    3 - Listar todos os discos
                    4 - Buscar por título
                    5 - Buscar por artista
                    6 - Alugar disco
                    7 - Devolver disco
                    0 - Sair
                    ================================
                    """);

            System.out.println("Escolha uma opção:");

            opcao = leitor.nextInt();
            leitor.nextLine();

            switch (opcao) {

                case 1:
                    cadastrarDisco();
                    break;

                case 2:
                    cadastrarDiscoEspecial();
                    break;

                case 3:
                    listarDiscos();
                    break;

                case 4:
                    buscarPorTitulo();
                    break;

                case 5:
                    buscarPorArtista();
                    break;

                case 6:
                    alugarDisco();
                    break;

                case 7:
                    devolverDisco();
                    break;

                case 0:
                    System.out.println("Obrigada pela visita!");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }
        }

        leitor.close();
    }

    public void cadastrarDisco() {

        System.out.println("Título:");
        String titulo = leitor.nextLine();

        System.out.println("Artista:");
        String artista = leitor.nextLine();

        System.out.println("Gênero:");
        String genero = leitor.nextLine();

        System.out.println("Ano:");
        Integer ano = leitor.nextInt();

        System.out.println("Preço da locação:");
        Double preco = leitor.nextDouble();
        leitor.nextLine();

        Disco disco = new Disco(
                null,
                titulo,
                artista,
                genero,
                ano,
                preco,
                true
        );

        locadora.cadastrarDisco(disco);
    }

    public void cadastrarDiscoEspecial() {

        System.out.println("Título:");
        String titulo = leitor.nextLine();

        System.out.println("Artista:");
        String artista = leitor.nextLine();

        System.out.println("Gênero:");
        String genero = leitor.nextLine();

        System.out.println("Ano:");
        Integer ano = leitor.nextInt();

        System.out.println("Preço da locação:");
        Double preco = leitor.nextDouble();
        leitor.nextLine();

        System.out.println("Edição limitada? (sim/não)");
        String resposta = leitor.nextLine();

        Boolean edicaoLimitada =
                resposta.equalsIgnoreCase("sim");

        System.out.println("Número da edição:");
        Integer numeroEdicao = leitor.nextInt();
        leitor.nextLine();

        System.out.println("Conteúdo extra:");
        String conteudoExtra = leitor.nextLine();

        DiscoEspecial disco = new DiscoEspecial(
                null,
                titulo,
                artista,
                genero,
                ano,
                preco,
                true,
                edicaoLimitada,
                numeroEdicao,
                conteudoExtra
        );

        locadora.cadastrarDisco(disco);
    }

    public void listarDiscos() {

        List<Disco> discos = locadora.listarDiscos();

        if (discos.isEmpty()) {

            System.out.println("Nenhum disco cadastrado.");

        } else {

            for (Disco disco : discos) {
                System.out.println(disco);
            }
        }
    }

    public void buscarPorTitulo() {

        System.out.println("Digite o título:");

        String titulo = leitor.nextLine();

        List<Disco> discos =
                locadora.buscarPorTitulo(titulo);

        if (discos.isEmpty()) {

            System.out.println("Nenhum disco encontrado.");

        } else {

            for (Disco disco : discos) {
                System.out.println(disco);
            }
        }
    }

    public void buscarPorArtista() {

        System.out.println("Digite o artista:");

        String artista = leitor.nextLine();

        List<Disco> discos =
                locadora.buscarPorArtista(artista);

        if (discos.isEmpty()) {

            System.out.println("Nenhum disco encontrado.");

        } else {

            for (Disco disco : discos) {
                System.out.println(disco);
            }
        }
    }

    public void alugarDisco() {

        System.out.println("DISCOS DISPONÍVEIS");

        List<Disco> discos = locadora.listarDiscos();

        Boolean encontrou = false;

        for (Disco disco : discos) {

            if (disco.getDisponivel()) {

                System.out.println(
                        "ID: " + disco.getId() +
                                " | Título: " + disco.getTitulo() +
                                " | Preço: R$ " + disco.getPrecoLocacao()
                );

                encontrou = true;
            }
        }

        if (!encontrou) {
            System.out.println("Nenhum disco disponível.");
            return;
        }

        System.out.println("Digite o ID do disco:");

        Integer id = leitor.nextInt();
        leitor.nextLine();

        locadora.alugarDisco(id);
    }

    public void devolverDisco() {

        System.out.println("DISCOS ALUGADOS");

        List<Disco> discos = locadora.listarDiscos();

        Boolean encontrou = false;

        for (Disco disco : discos) {

            if (!disco.getDisponivel()) {

                System.out.println(
                        "ID: " + disco.getId() +
                                " | Título: " + disco.getTitulo()
                );

                encontrou = true;
            }
        }

        if (!encontrou) {
            System.out.println("Nenhum disco alugado.");
            return;
        }

        System.out.println("Digite o ID do disco:");

        Integer id = leitor.nextInt();
        leitor.nextLine();

        locadora.devolverDisco(id);
    }
}
