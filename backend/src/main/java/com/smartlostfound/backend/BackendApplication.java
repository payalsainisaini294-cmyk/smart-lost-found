
package com.smartlostfound.backend;

import java.net.InetSocketAddress;
import java.net.Socket;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class BackendApplication {

    public static void main(String[] args) {

        System.out.println("===== TIDB CONNECTION TEST START =====");

        try (Socket socket = new Socket()) {

            socket.connect(
                new InetSocketAddress(
                    "gateway01.ap-southeast-1.prod.aws.tidbcloud.com",
                    4000
                ),
                8000
            );

            System.out.println("TIDB NETWORK: CONNECTED");

        } catch (Exception e) {

            System.out.println("TIDB NETWORK: FAILED");
            System.out.println("ERROR: " + e.getMessage());

        }

        System.out.println("===== TIDB CONNECTION TEST END =====");

        SpringApplication.run(BackendApplication.class, args);
    }
}
