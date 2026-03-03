package SpringStock.SpringStock.controller;

import SpringStock.SpringStock.mapperStruct.category.CategoryDTO;
import SpringStock.SpringStock.mapperStruct.category.OutputCategoryDTO;
import SpringStock.SpringStock.service.product.CategoryService;
import SpringStock.SpringStock.swaggerDoc.CategorySwagger;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/Category")
@Tag(name = "Category", description = "Organize inventory into logical groups.")
public class CategoryController implements CategorySwagger {
    private final CategoryService service;

    @GetMapping("/search-all")
    @Override
    public List<OutputCategoryDTO> listAll(){
        return service.listAll();
    }

    @PostMapping("/create")
    @Override
    public OutputCategoryDTO create(@RequestBody CategoryDTO dto){
        return service.create(dto);
    }

    @PutMapping("/update/{id}")
    @Override
    public OutputCategoryDTO update(@PathVariable UUID id, @RequestBody CategoryDTO dto){
        return service.update(dto, id);
    }

    @DeleteMapping("/delete/{id}")
    @Override
    public void delete(@PathVariable UUID id){
        service.delete(id);
    }
}
