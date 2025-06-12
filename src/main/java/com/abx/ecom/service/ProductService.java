package com.abx.ecom.service;

import com.abx.ecom.model.Product;
import com.abx.ecom.repository.ProductRepo;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    private final ProductRepo productRepo;

    public ProductService(ProductRepo productRepo) {
        this.productRepo = productRepo;
    }

    public Product createProduct(Product product) {
        return productRepo.save(product);
    }

    public List<Product> getAllProducts() {
       return productRepo.findAll();
    }

    public Product getProductById(Long id) {
        return productRepo.findById(id).orElse(null);
    }

    public Product updateProduct(Product product) {
        Product existingProduct = productRepo.findById(product.getId()).orElse(null);
        if (existingProduct != null) {
            return productRepo.save(product);
        }
        return null;
    }

    public void deleteProduct(Long id) {
        productRepo.deleteById(id);
    }

}