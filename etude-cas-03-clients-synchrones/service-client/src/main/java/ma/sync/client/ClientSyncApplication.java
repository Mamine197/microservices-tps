package ma.sync.client;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.context.annotation.Bean;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.Map;

@SpringBootApplication
@EnableFeignClients
@RestController
public class ClientSyncApplication {
    public static void main(String[] args) {
        SpringApplication.run(ClientSyncApplication.class, args);
    }

    @Bean
    @LoadBalanced
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }

    @Bean
    @LoadBalanced
    public WebClient.Builder webClientBuilder() {
        return WebClient.builder();
    }

    @FeignClient(name = "SERVICE-VOITURE")
    public interface VoitureFeignClient {
        @GetMapping("/api/cars/byClient/{clientId}")
        Map<String, Object> getCarByClient(@PathVariable("clientId") Long clientId);
    }

    private final RestTemplate restTemplate;
    private final VoitureFeignClient feignClient;
    private final WebClient.Builder webClientBuilder;

    public ClientSyncApplication(RestTemplate restTemplate,
                                 VoitureFeignClient feignClient,
                                 WebClient.Builder webClientBuilder) {
        this.restTemplate = restTemplate;
        this.feignClient = feignClient;
        this.webClientBuilder = webClientBuilder;
    }

    @GetMapping("/api/clients/{id}/car/rest")
    public Map<?, ?> getViaRestTemplate(@PathVariable Long id) {
        return restTemplate.getForObject("http://SERVICE-VOITURE/api/cars/byClient/" + id, Map.class);
    }

    @GetMapping("/api/clients/{id}/car/feign")
    public Map<String, Object> getViaFeign(@PathVariable Long id) {
        return feignClient.getCarByClient(id);
    }

    @GetMapping("/api/clients/{id}/car/webclient")
    public Map<?, ?> getViaWebClient(@PathVariable Long id) {
        return webClientBuilder.build()
                .get()
                .uri("http://SERVICE-VOITURE/api/cars/byClient/" + id)
                .retrieve()
                .bodyToMono(Map.class)
                .block();
    }
}
