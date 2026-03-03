package SpringStock.SpringStock.repository;

import SpringStock.SpringStock.model.Product.Category;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface CategoryRepository extends JpaRepository<Category, UUID> {
}
