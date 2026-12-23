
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

        System.out.println("===== TIDB CONNECTION DIAGNOSTIC TEST =====");

        String url = System.getenv("DB_URL");
        String username = System.getenv("DB_USERNAME");
        String password = System.getenv("DB_PASSWORD");

        if (url == null || username == null || password == null) {
            System.out.println("ERROR: DB environment variable missing.");
        } else {

            Properties properties = new Properties();
            properties.setProperty("user", username);
            properties.setProperty("password", password);
            properties.setProperty("connectTimeout", "10000");

            for (int i = 1; i <= 5; i++) {

                System.out.println("CONNECTION ATTEMPT: " + i);

                try (Connection connection =
                        DriverManager.getConnection(url, properties)) {

                    System.out.println("CONNECTION " + i + ": SUCCESS");

                    try (var statement = connection.createStatement();
                         var result = statement.executeQuery("SELECT 1")) {

                        if (result.next()) {
                            System.out.println("QUERY " + i + ": SUCCESS");
                        }
                    }

                } catch (SQLException e) {
                    System.out.println("CONNECTION " + i + ": FAILED");
                    System.out.println("SQL STATE: " + e.getSQLState());
                    System.out.println("ERROR CODE: " + e.getErrorCode());
                    System.out.println("ERROR: " + e.getMessage());
                }

                try {
                    Thread.sleep(2000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
        }

        System.out.println("===== DIAGNOSTIC TEST END =====");

        SpringApplication.run(BackendApplication.class, args);
    }
}

