package SpringStock.SpringStock.mapperStruct.category;

import SpringStock.SpringStock.mapperStruct.MapperGeneric;
import SpringStock.SpringStock.model.Product.Category;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface MapperCategory extends MapperGeneric<CategoryDTO, Category> {
    OutputCategoryDTO toOutputDTO(Category entity);
    List<OutputCategoryDTO> toListOutputDTO(List<Category> entity);
}
