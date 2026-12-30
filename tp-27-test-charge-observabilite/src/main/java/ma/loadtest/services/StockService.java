package ma.loadtest.services;

import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import ma.loadtest.entities.StockItem;
import ma.loadtest.repositories.StockItemRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class StockService {
    private final StockItemRepository repository;

    public StockService(StockItemRepository repository) {
        this.repository = repository;
    }

    @Transactional
    @RateLimiter(name = "stockApi")
    public StockItem decrementStock(Long id, int amount) {
        StockItem item = repository.findByIdForUpdate(id)
                .orElseThrow(() -> new IllegalArgumentException("Article introuvable"));
        if (item.getQuantity() < amount) {
            throw new IllegalStateException("Stock insuffisant");
        }
        item.setQuantity(item.getQuantity() - amount);
        return repository.save(item);
    }
}
