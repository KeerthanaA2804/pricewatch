package com.pricewatch.backend.controller;

import com.pricewatch.backend.model.Product;
import com.pricewatch.backend.security.JwtUtil;
import com.pricewatch.backend.service.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins = "http://localhost:3000")
public class ProductController {

    private final ProductService productService;
    private final JwtUtil jwtUtil;

    public ProductController(ProductService productService,
                            JwtUtil jwtUtil) {
        this.productService = productService;
        this.jwtUtil = jwtUtil;
    }

    // Helper method to get email from token
    private String getEmailFromToken(String authHeader) {
        String token = authHeader.substring(7);
        return jwtUtil.extractEmail(token);
    }

    // Add product
    @PostMapping("/add")
    public ResponseEntity<Product> addProduct(
            @RequestHeader("Authorization") String authHeader,
            @RequestBody Product product) {
        String email = getEmailFromToken(authHeader);
        return ResponseEntity.ok(productService.addProduct(email, product));
    }

    // Get all products
    @GetMapping("/list")
    public ResponseEntity<List<Product>> getProducts(
            @RequestHeader("Authorization") String authHeader) {
        String email = getEmailFromToken(authHeader);
        return ResponseEntity.ok(productService.getProducts(email));
    }

    // Delete product
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
        return ResponseEntity.ok("Product deleted successfully!");
    }
}