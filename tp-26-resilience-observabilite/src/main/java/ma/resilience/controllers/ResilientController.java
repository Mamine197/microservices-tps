package ma.resilience.controllers;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class ResilientController {
    @Value("${server.port:8080}")
    private String port;

    @GetMapping("/api/quote")
    @CircuitBreaker(name = "pricingService", fallbackMethod = "fallbackQuote")
    @Retry(name = "pricingService")
    public Map<String, Object> getQuote(@RequestParam(defaultValue = "false") boolean fail) {
        if (fail) {
            throw new RuntimeException("Service externe indisponible");
        }
        return Map.of("price", 199.99, "instancePort", port, "status", "OK");
    }

    public Map<String, Object> fallbackQuote(boolean fail, Throwable t) {
        return Map.of("price", 0.0, "instancePort", port, "status", "FALLBACK", "reason", t.getMessage());
    }
}
