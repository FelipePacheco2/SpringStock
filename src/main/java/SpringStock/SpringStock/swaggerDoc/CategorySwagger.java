package SpringStock.SpringStock.swaggerDoc;

import SpringStock.SpringStock.mapperStruct.category.CategoryDTO;
import SpringStock.SpringStock.mapperStruct.category.OutputCategoryDTO;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

public interface CategorySwagger {
    @GetMapping("/search-all")
    List<OutputCategoryDTO> listAll();

    @PostMapping("/create")
    OutputCategoryDTO create(@RequestBody CategoryDTO dto);

    @PutMapping("/update/{id}")
    OutputCategoryDTO update(@PathVariable UUID id, @RequestBody CategoryDTO dto);

    @DeleteMapping("/delete/{id}")
    void delete(@PathVariable UUID id);
}
