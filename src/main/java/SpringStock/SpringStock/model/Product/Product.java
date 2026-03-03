package SpringStock.SpringStock.model.Product;

import jakarta.persistence.*;
import lombok.*;
import SpringStock.SpringStock.model.Stock;

import java.util.UUID;

@Entity
@Table(name="product")
@Getter @Setter
@AllArgsConstructor @NoArgsConstructor
@EqualsAndHashCode
public class Product {

    @Id @GeneratedValue
    private UUID id;

    @Column(name="name", nullable = false, unique = true, length = 10)
    private String name;

    @Column(name="description", nullable = false, length = 50)
    private String description;

    @ManyToOne
    @JoinColumn(name = "category_id", nullable = false)
    private Category category;

    @ManyToOne
    @JoinColumn(name = "type_id", nullable = false)
    private Type type;

    @OneToOne(mappedBy = "product", cascade = CascadeType.PERSIST)
    private Stock stock;

    @Column(name = "amount_minimum", nullable = false)
    private int amountMinimum;

    public void setStock(Stock stock){
        this.stock = stock;
        stock.setProduct(this);
    }
}
