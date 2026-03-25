package co.istad.lay.springwebmvc.repository;

import co.istad.lay.springwebmvc.domain.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends
        JpaRepository<Product, String> {
}