package school.sptech;

import java.util.List;

public class Main {

    public static void main(String[] args) {

        DiscoDAO discoDAO = new DiscoDAO();

        List<Disco> discos = discoDAO.listarDiscos();

        for (Disco disco : discos) {
            System.out.println(disco);
        }
    }
}