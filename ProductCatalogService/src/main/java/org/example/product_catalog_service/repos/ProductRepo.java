package org.example.product_catalog_service.repos;

import org.example.product_catalog_service.models.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ProductRepo extends JpaRepository<Product,Long> {

    Optional<Product> findById(Long id);

    Product save(Product product);

    void deleteById(Long id);

    Page<Product> findByName(String name, Pageable pageable);
}
