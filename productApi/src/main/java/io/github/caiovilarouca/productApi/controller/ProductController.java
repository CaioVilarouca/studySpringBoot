package io.github.caiovilarouca.productApi.controller;

import io.github.caiovilarouca.productApi.entity.Product;
import io.github.caiovilarouca.productApi.repository.ProductRepository;
import io.github.caiovilarouca.productApi.service.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("product")
public class ProductController {

    private final ProductService productService;
    private final ProductRepository productRepository;

    public ProductController(ProductService productService, ProductRepository productRepository) {
        this.productService = productService;
        this.productRepository = productRepository;
    }

    @PostMapping
    public Product create(@RequestBody Product product) {
        return productService.create(product);
    }

    @GetMapping("{id}")
    public Product findById(@PathVariable UUID id) {
        return productService.findById(id);
    }

    @DeleteMapping("{id}")
    public void delete(@PathVariable UUID id) {
        productService.delete(id);
    }

    @PutMapping("{id}")
    public Product update(@PathVariable UUID id,@RequestBody Product product) {
        return productService.update(id, product);
    }

    @GetMapping
    public List<Product> query(@RequestParam("name") String name) {
    }
}
