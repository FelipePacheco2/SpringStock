package SpringStock.SpringStock.model;

import jakarta.persistence.*;
import lombok.*;
import SpringStock.SpringStock.model.Product.Product;

import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(name="Stock")
@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor @EqualsAndHashCode
public class Stock {

    @Id @GeneratedValue
    private UUID id;

    @OneToOne
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    @Column(name="sku", nullable = false, unique = true, length = 10)
    private String sku;

    @Column(name="amount", nullable = false)
    private int amount;

    @Column(name="value_sale", nullable = false)
    private BigDecimal valueSale;

    @Column(name="value_buy", nullable = false)
    private BigDecimal valueBy;
}
