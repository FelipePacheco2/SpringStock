package SpringStock.SpringStock.assembler;

import SpringStock.SpringStock.controller.CategoryController;
import SpringStock.SpringStock.mapperStruct.category.CategoryDTO;
import SpringStock.SpringStock.mapperStruct.category.MapperCategory;
import SpringStock.SpringStock.mapperStruct.category.OutputCategoryDTO;
import SpringStock.SpringStock.model.Product.Category;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.mvc.RepresentationModelAssemblerSupport;
import org.springframework.stereotype.Component;

import java.util.UUID;

import static org.springframework.data.jpa.domain.AbstractPersistable_.id;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@Component
public class CategoryAssembler extends
        RepresentationModelAssemblerSupport<OutputCategoryDTO, EntityModel<OutputCategoryDTO>> {

    private final MapperCategory mapper;

    public CategoryAssembler() {
        super(CategoryController.class, OutputCategoryDTO.class);
        this.mapper = mapper;
    }

    @Override
    public EntityModel<OutputCategoryDTO> toModel (OutputCategoryDTO dto){
        OutputCategoryDTO dto = mapper.toOutputDTO(entity);

        CategoryController controller = methodOn(CategoryController.class);
        return EntityModel.of(dto,
                linkTo(controller.listAll()).withRel("find-All").withType("GET"),
                linkTo(controller.create(null)).withRel("create-category").withType("POST"),
                linkTo(controller.update(entity.getId(), null)).withRel("Update-category").withType("PUT")
        );
    }
}
