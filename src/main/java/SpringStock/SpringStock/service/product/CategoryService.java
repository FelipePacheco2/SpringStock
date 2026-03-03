package SpringStock.SpringStock.service.product;

import SpringStock.SpringStock.mapperStruct.category.CategoryDTO;
import SpringStock.SpringStock.mapperStruct.category.MapperCategory;
import SpringStock.SpringStock.mapperStruct.category.OutputCategoryDTO;
import SpringStock.SpringStock.model.Product.Category;
import SpringStock.SpringStock.repository.CategoryRepository;
import SpringStock.SpringStock.exception.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CategoryService {
    private final CategoryRepository repository;
    private final MapperCategory mapper;


    public List<OutputCategoryDTO> listAll(){
        return mapper.toListOutputDTO(repository.findAll());
    }

    @Transactional
    public OutputCategoryDTO create(CategoryDTO dto){
        return mapper.toOutputDTO(repository.save(mapper.toEntity(dto)));
    }

    @Transactional
    public OutputCategoryDTO update(CategoryDTO dto, UUID id){
        Category entity = findUUID(id);
        mapper.updateEntityFromDTO(dto, entity);
        return mapper.toOutputDTO(repository.save(entity));
    }

    @Transactional
    public void delete(UUID id){
        Category entity = findUUID(id);
        repository.delete(entity);
    }

    public Category findUUID(UUID id){
       return repository.findById(id)
                .orElseThrow(EntityNotFoundException::new);
    }
}
