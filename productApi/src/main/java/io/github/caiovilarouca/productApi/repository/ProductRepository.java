package io.github.caiovilarouca.productApi.repository;

import io.github.caiovilarouca.productApi.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface ProductRepository extends JpaRepository<Product, UUID> {
    List<Product> findByName(String name);
}
