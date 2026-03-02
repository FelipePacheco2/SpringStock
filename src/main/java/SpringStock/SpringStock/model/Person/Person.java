package SpringStock.SpringStock.model.Person;

import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@MappedSuperclass
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public abstract class Person {
    @Id @GeneratedValue
    private UUID id;

    @Column(name="name", nullable = false)
    private String name;
}
// Criar depois um cadastro de pessoas Sla vamo ver