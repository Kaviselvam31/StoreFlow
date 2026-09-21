package com.storeflow.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

import com.storeflow.entity.Product;
import com.storeflow.service.ProductService;

@RestController
@RequestMapping("/product")
@Validated
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    // =========================
    // SAVE PRODUCT
    // =========================
    @PostMapping
    public Product saveProduct(
            @Valid @RequestBody Product product) {

        return productService.saveProduct(product);
    }

    // =========================
    // GET ALL ACTIVE PRODUCTS
    // =========================
    @GetMapping
    public List<Product> getAllProducts() {
        return productService.getAllActiveProducts();
    }

    // =========================
    // GET PRODUCT BY ID
    // =========================
    @GetMapping("/{id}")
    public Optional<Product> getProductById(
            @PathVariable int id) {

        return productService.getProductById(id);
    }

    // =========================
    // UPDATE PRODUCT
    // =========================
    @PutMapping("/{id}")
    public Product updateProduct(
            @PathVariable int id,
            @Valid @RequestBody Product product) {

        return productService.updateProduct(id, product);
    }

    // =========================
    // SOFT DELETE PRODUCT
    // =========================
    @DeleteMapping("/{id}")
    public String deleteProduct(
            @PathVariable int id) {

        return productService.deleteProduct(id);
    }
}