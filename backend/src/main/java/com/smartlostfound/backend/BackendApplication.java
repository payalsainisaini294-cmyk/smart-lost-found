
package com.smartlostfound.backend;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class BackendApplication {

    public static void main(String[] args) {

        System.out.println("===== TIDB JDBC LOGIN TEST =====");

        String url = System.getenv("DB_URL");
        String username = System.getenv("DB_USERNAME");
        String password = System.getenv("DB_PASSWORD");

        if (url == null || username == null || password == null) {
            System.out.println("ERROR: Required DB environment variable is missing.");
        } else {
            try {
                Properties properties = new Properties();
                properties.setProperty("user", username);
                properties.setProperty("password", password);
                properties.setProperty("connectTimeout", "10000");

                try (Connection connection =
                        DriverManager.getConnection(url, properties)) {

                    System.out.println("TIDB JDBC LOGIN: SUCCESS");

                    try (var statement = connection.createStatement();
                         var result = statement.executeQuery("SELECT 1")) {

                        if (result.next()) {
                            System.out.println("TIDB QUERY TEST: SUCCESS");
                        }
                    }

                    System.out.println("TIDB METADATA TEST: "
                            + connection.getMetaData().getDatabaseProductName());
                }

            } catch (SQLException e) {
                System.out.println("TIDB JDBC LOGIN: FAILED");
                System.out.println("SQL STATE: " + e.getSQLState());
                System.out.println("ERROR CODE: " + e.getErrorCode());
                System.out.println("ERROR MESSAGE: " + e.getMessage());
            }
        }

        System.out.println("===== TIDB JDBC LOGIN TEST END =====");

        SpringApplication.run(BackendApplication.class, args);
    }
}
