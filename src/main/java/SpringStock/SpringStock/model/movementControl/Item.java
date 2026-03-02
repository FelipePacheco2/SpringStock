package SpringStock.SpringStock.model.movementControl;

import jakarta.persistence.*;
import SpringStock.SpringStock.Enum.MovementStatus;
import lombok.*;
import SpringStock.SpringStock.model.Stock;

@Entity
@Table(name="item")
@Getter @Setter
@EqualsAndHashCode
@AllArgsConstructor @NoArgsConstructor
public class Item {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="stock_sku", referencedColumnName = "sku")
    private Stock stock;

    @Column(name = "amount", nullable = false)
    private int amount;

    @Enumerated(EnumType.STRING)
    @Column(name="type_movement", nullable = false)
    private MovementStatus typeMovement;
}
