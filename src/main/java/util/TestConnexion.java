package util;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class TestConnexion {

    public static void main(String[] args) {
        String[] tables = {
                "menage", "appareil", "budget",
                "consommation", "simulation", "recommandation"
        };

        try (Connection c = DatabaseConnection.getConnection();
             Statement st = c.createStatement()) {

            System.out.println("Connexion MySQL OK");
            System.out.println("Base : " + c.getCatalog());
            System.out.println("-----------------------------");

            for (String table : tables) {
                try (ResultSet rs = st.executeQuery("SELECT COUNT(*) FROM " + table)) {
                    rs.next();
                    System.out.println(table + " : " + rs.getInt(1) + " ligne(s)");
                } catch (SQLException e) {
                    System.out.println(table + " : TABLE ABSENTE (" + e.getMessage() + ")");
                }
            }

        } catch (SQLException e) {
            System.out.println("Echec de la connexion : " + e.getMessage());
        }
    }
}
