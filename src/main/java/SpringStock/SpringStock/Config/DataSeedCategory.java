package SpringStock.SpringStock.Config;

import SpringStock.SpringStock.model.Product.Category;
import SpringStock.SpringStock.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
@RequiredArgsConstructor
public class DataSeedCategory {
    private  final CategoryRepository repository;
    @Bean
    CommandLineRunner initDatabase(CategoryRepository repository) {
        return args -> {
            if (repository.count() == 0) {
                Category c1 = new Category();
                c1.setName("Mebranas");

                Category c2 = new Category();
                c2.setName("Lonas");

                Category c3 = new Category();
                c3.setName("Pranchas");

                Category c4 = new Category();
                c4.setName("Acessorios");

                repository.saveAll(List.of(c1, c2));
                System.out.println("Data Seed: Categorias inseridas com sucesso!");
            }
        };
    }
}
