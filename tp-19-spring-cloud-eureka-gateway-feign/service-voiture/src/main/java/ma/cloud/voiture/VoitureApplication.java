package ma.cloud.voiture;

import ma.cloud.voiture.entities.Voiture;
import ma.cloud.voiture.repositories.VoitureRepository;
import ma.cloud.voiture.services.ClientService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;

@EnableFeignClients
@SpringBootApplication
public class VoitureApplication {
    public static void main(String[] args) {
        SpringApplication.run(VoitureApplication.class, args);
    }

    @Bean
    CommandLineRunner initialiserBaseH2(VoitureRepository voitureRepository, ClientService clientService) {
        return args -> {
            var c1 = clientService.clientById(1L);
            var c2 = clientService.clientById(2L);
            voitureRepository.save(new Voiture(null, "Toyota", "A 25 333", "Corolla", c2.getId(), c2));
            voitureRepository.save(new Voiture(null, "Renault", "B 6 3456", "Megane", c2.getId(), c2));
            voitureRepository.save(new Voiture(null, "Peugeot", "A 55 4444", "301", c1.getId(), c1));
        };
    }
}
