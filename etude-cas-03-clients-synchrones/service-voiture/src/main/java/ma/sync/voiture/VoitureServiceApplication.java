package ma.sync.voiture;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@SpringBootApplication
@RestController
public class VoitureServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(VoitureServiceApplication.class, args);
    }

    @GetMapping("/api/cars/byClient/{clientId}")
    public Map<String, Object> getCarByClient(@PathVariable Long clientId) throws InterruptedException {
        Thread.sleep(20);
        return Map.of(
                "id", 10,
                "marque", "Toyota",
                "modele", "Yaris",
                "clientId", clientId
        );
    }
}
