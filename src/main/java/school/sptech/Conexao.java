
package school.sptech;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {

    public Connection conectar() {

        try {

            Connection conexao = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/vinyl_shop",
                    System.getenv("VINYL_DB_USER"),
                    System.getenv("VINYL_DB_PASSWORD")
            );

            return conexao;

        } catch (SQLException erro) {

            System.out.println("Erro ao conectar ao banco!");
            System.out.println(erro.getMessage());

            return null;
        }
    }
}
