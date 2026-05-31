package com.example.simpleecommerceapp.service;

import entity.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import repo.ProductRepo;

import java.util.List;

@Service
public class ProductService {
    @Autowired
    private ProductRepo productRepo;

    public List<Product> getAllProduct() {
        return productRepo.findAll();
    }

    public Product getProductById(Long id) {
        return productRepo.findById(id).orElseThrow(() -> new RuntimeException("Product with ID " + id + " not found"));
    }

    public void createProduct(Product product) {
        productRepo.save(product);
    }

    public void updateProduct(Product product) {
        productRepo.findById(product.getId()).orElseThrow(() -> new RuntimeException("Product with ID " + product.getId() + " not found"));
        productRepo.save(product);
    }

    public void deleteProduct(Long id) {
        productRepo.findById(id).orElseThrow(() -> new RuntimeException("Product with id " + id + " not found"));
        productRepo.deleteById(id);
    }

    public Product findProductByName(String name) {
        return productRepo.findByName(name);
    }
}
