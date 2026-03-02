package SpringStock.SpringStock.model.movementControl;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name="control_input")
@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = false)
public class MovementInput extends Movement {

    @Column(name="number_invoice")
    private String numberInvoice;

    @Column(name="caterer")
    private String caterer;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinTable(
            name = "control_input_item", // Cria uma tabela intermediária exclusiva para Entrada
            joinColumns = @JoinColumn(name = "input_id"),
            inverseJoinColumns = @JoinColumn(name = "item_id"))
    private List<Item> listItem;
}
