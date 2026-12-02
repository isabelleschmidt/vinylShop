package school.sptech;

import java.util.List;

public class Main {

    public static void main(String[] args) {

        DiscoDAO discoDAO = new DiscoDAO();

        List<DiscoEspecial> discos =
                discoDAO.listarDiscosEspeciais();

        for (DiscoEspecial disco : discos) {
            System.out.println(disco);
        }
    }
}