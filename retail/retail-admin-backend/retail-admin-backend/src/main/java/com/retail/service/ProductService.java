package com.retail.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.retail.entity.Product;
import com.retail.repository.ProductRepository;

@Service
public class ProductService {

    private final ProductRepository
            productRepository;

    public ProductService(
            ProductRepository productRepository
    ) {
        this.productRepository =
                productRepository;
    }

    public List<Product> getAllProducts() {

        return productRepository.findAll();
    }

    public Product addProduct(
            Product product
    ) {

        return productRepository.save(
                product
        );
    }
    public Product updateProduct(
            Long id,
            Product updatedProduct
    ) {

        Product existing =
                productRepository
                        .findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Product not found"
                                )
                        );

        existing.setName(
                updatedProduct.getName()
        );

        existing.setCategory(
                updatedProduct.getCategory()
        );

        existing.setPrice(
                updatedProduct.getPrice()
        );

        return productRepository.save(
                existing
        );
    }
    public void deleteProduct(
            Long id
    ) {

        Product product =
                productRepository
                        .findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Product not found"
                                )
                        );

        productRepository.delete(product);
    }
}