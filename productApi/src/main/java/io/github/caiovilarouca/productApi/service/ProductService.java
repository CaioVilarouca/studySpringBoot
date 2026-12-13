package io.github.caiovilarouca.productApi.service;

import io.github.caiovilarouca.productApi.entity.Product;
import io.github.caiovilarouca.productApi.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public Product create(Product product){
        return productRepository.save(product);
    }

    public Product findById(UUID id) {
        return productRepository.findById(id).orElse(null);
    }

    public void delete(UUID id) {
        productRepository.deleteById(id);
    }

    public Product update(UUID id, Product product) {

        Product newProduct = findById(id);

        newProduct.setName(product.getName());
        newProduct.setDescription(product.getDescription());
        newProduct.setPrice(product.getPrice());
        newProduct.setActive(product.getActive());

        return productRepository.save(newProduct);
    }
}
