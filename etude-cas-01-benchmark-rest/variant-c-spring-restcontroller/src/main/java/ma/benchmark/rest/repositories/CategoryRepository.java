package ma.benchmark.rest.repositories;

import ma.benchmark.rest.entities.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {
}
