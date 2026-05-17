package com.retail.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.retail.entity.Product;
import com.retail.service.ProductService;

@RestController
@RequestMapping("/api/products")

@CrossOrigin(origins = "*")

public class ProductController {

    private final ProductService
            productService;

    public ProductController(
            ProductService productService
    ) {
        this.productService =
                productService;
    }

    @GetMapping
    public List<Product> getProducts() {

        return productService
                .getAllProducts();
    }

    @PostMapping
    public Product addProduct(
            @RequestBody Product product
    ) {

        return productService
                .addProduct(product);
    }
    @PutMapping("/{id}")

    public Product updateProduct(
            @PathVariable Long id,
            @RequestBody Product updatedProduct
    ) {

        return productService
                .updateProduct(
                        id,
                        updatedProduct
                );
    }
    @DeleteMapping("/{id}")

    public String deleteProduct(
            @PathVariable Long id
    ) {

        productService.deleteProduct(id);

        return "Product deleted successfully";
    }
}