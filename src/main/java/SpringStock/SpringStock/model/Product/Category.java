package SpringStock.SpringStock.model.Product;

import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity
@Table(name="category")
@Getter @Setter
@EqualsAndHashCode
@NoArgsConstructor @AllArgsConstructor
public class Category {
    @Id @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name="name", nullable = false, unique = true, length = 20)
    private String name;
}
