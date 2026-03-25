package co.istad.lay.springwebmvc.repository;

import co.istad.lay.springwebmvc.domain.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {
}
