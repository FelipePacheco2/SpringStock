package SpringStock.SpringStock.model.movementControl;

import jakarta.persistence.*;
import lombok.*;
import SpringStock.SpringStock.model.Person.Customer;

import java.util.List;

@Entity
@Table(name="control_output")
@Getter @Setter
@AllArgsConstructor @NoArgsConstructor
@EqualsAndHashCode(callSuper = false)
public class MovementOutput extends Movement{
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="customer")
    private Customer customer;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinTable(
            name = "control_output_item", // Cria uma tabela intermediária exclusiva para saida
            joinColumns = @JoinColumn(name = "output_id"),
            inverseJoinColumns = @JoinColumn(name = "item_id"))
    private List<Item> listItem;
}
