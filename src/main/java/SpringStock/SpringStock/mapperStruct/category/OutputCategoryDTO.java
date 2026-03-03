package SpringStock.SpringStock.mapperStruct.category;

import lombok.Getter;
import lombok.Setter;
import org.springframework.hateoas.RepresentationModel;

import java.util.UUID;

@Getter @Setter
public class OutputCategoryDTO extends RepresentationModel<OutputCategoryDTO> {
   private UUID id;
   private String name;
} //Saida
