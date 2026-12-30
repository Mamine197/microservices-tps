package ma.loadtest.entities;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class StockItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String sku;
    private int quantity;

    @Version
    private Long version;
}
