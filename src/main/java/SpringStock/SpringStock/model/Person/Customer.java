package SpringStock.SpringStock.model.Person;


import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.*;

@Entity
@Table(name="customer")
@Getter
@Setter @NoArgsConstructor
@EqualsAndHashCode(callSuper = false)
public class Customer extends Person{
    //continua.....
}
