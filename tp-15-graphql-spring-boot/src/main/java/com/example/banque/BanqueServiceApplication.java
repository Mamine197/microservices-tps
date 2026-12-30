package com.example.banque;

import com.example.banque.entities.Compte;
import com.example.banque.entities.TypeCompte;
import com.example.banque.repositories.CompteRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.Date;

@SpringBootApplication
public class BanqueServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(BanqueServiceApplication.class, args);
    }

    @Bean
    CommandLineRunner start(CompteRepository compteRepository) {
        return args -> {
            compteRepository.save(new Compte(null, 5000.0, new Date(), TypeCompte.COURANT));
            compteRepository.save(new Compte(null, 12000.0, new Date(), TypeCompte.EPARGNE));
        };
    }
}
