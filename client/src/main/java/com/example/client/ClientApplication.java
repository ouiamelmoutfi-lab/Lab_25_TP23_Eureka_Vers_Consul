package com.example.client;

import java.util.List;
import com.example.client.entities.Client;
import com.example.client.repositories.ClientRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
@EnableDiscoveryClient
public class ClientApplication {
    public static void main(String[] args) {
        SpringApplication.run(ClientApplication.class, args);
    }

    @Bean
    CommandLineRunner initializeClients(ClientRepository clients) {
        return args -> {
            if (clients.count() == 0) {
                clients.saveAll(List.of(
                        new Client(null, "Amine SAFI", 23f),
                        new Client(null, "Amal ALAOUI", 22f),
                        new Client(null, "Samir RAMI", 22f)));
            }
        };
    }
}
