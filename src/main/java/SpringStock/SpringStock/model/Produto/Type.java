package SpringStock.SpringStock.model.Produto;

import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity
@Table(name="type")
@Getter @Setter
@EqualsAndHashCode
@NoArgsConstructor @AllArgsConstructor
public class Type {
    @Id @GeneratedValue
    private UUID id;

    @Column(name="name", nullable = false, unique = true, length = 20)
    private String name;
}
