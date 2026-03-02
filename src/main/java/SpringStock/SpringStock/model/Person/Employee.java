package SpringStock.SpringStock.model.Person;


import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.*;

@Entity
@Table(name="employee")
@Getter  @Setter
@NoArgsConstructor
@EqualsAndHashCode(callSuper = false)
public class Employee extends Person {
    //vou continua relaxa
}
