package com.assignment.controller.ecommerce;

import com.assignment.model.ecommerce.Product;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    private List<Product> products = new ArrayList<>();

    public ProductController() {
        products.add(new Product(1L, "iPhone 15", "Latest Apple smartphone", 999.99, "Electronics", 50, "Apple"));
        products.add(new Product(2L, "Galaxy S24", "Samsung flagship phone", 899.99, "Electronics", 40, "Samsung"));
        products.add(new Product(3L, "MacBook Air", "Lightweight laptop", 1199.99, "Computers", 30, "Apple"));
        products.add(new Product(4L, "Dell XPS 13", "High performance laptop", 1299.99, "Computers", 25, "Dell"));
        products.add(new Product(5L, "AirPods Pro", "Wireless earbuds", 249.99, "Accessories", 100, "Apple"));
        products.add(
                new Product(6L, "Sony WH-1000XM5", "Noise cancelling headphones", 349.99, "Accessories", 60, "Sony"));
        products.add(new Product(7L, "Kindle Paperwhite", "E-reader", 139.99, "Electronics", 0, "Amazon"));
        products.add(new Product(8L, "iPad Pro", "Powerful tablet", 799.99, "Tablets", 45, "Apple"));
        products.add(
                new Product(9L, "Mechanical Keyboard", "RGB gaming keyboard", 150.00, "Accessories", 80, "Logitech"));
        products.add(
                new Product(10L, "Gaming Mouse", "Wireless precision mouse", 120.00, "Accessories", 70, "Logitech"));
    }

    @GetMapping
    public List<Product> getAllProducts(@RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int limit) {
        int start = page * limit;
        if (start >= products.size())
            return new ArrayList<>();
        int end = Math.min(start + limit, products.size());
        return products.subList(start, end);
    }

    @GetMapping("/{productId}")
    public ResponseEntity<Product> getProductById(@PathVariable Long productId) {
        return products.stream()
                .filter(p -> p.getProductId().equals(productId))
                .findFirst()
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }

    @GetMapping("/category/{category}")
    public List<Product> getProductsByCategory(@PathVariable String category) {
        return products.stream()
                .filter(p -> p.getCategory().equalsIgnoreCase(category))
                .collect(Collectors.toList());
    }

    @GetMapping("/brand/{brand}")
    public List<Product> getProductsByBrand(@PathVariable String brand) {
        return products.stream()
                .filter(p -> p.getBrand().equalsIgnoreCase(brand))
                .collect(Collectors.toList());
    }

    @GetMapping("/search")
    public List<Product> searchProducts(@RequestParam String keyword) {
        return products.stream()
                .filter(p -> p.getName().toLowerCase().contains(keyword.toLowerCase()) ||
                        p.getDescription().toLowerCase().contains(keyword.toLowerCase()))
                .collect(Collectors.toList());
    }

    @GetMapping("/price-range")
    public List<Product> getProductsByPriceRange(@RequestParam Double min, @RequestParam Double max) {
        return products.stream()
                .filter(p -> p.getPrice() >= min && p.getPrice() <= max)
                .collect(Collectors.toList());
    }

    @GetMapping("/in-stock")
    public List<Product> getInStockProducts() {
        return products.stream()
                .filter(p -> p.getStockQuantity() > 0)
                .collect(Collectors.toList());
    }

    @PostMapping
    public ResponseEntity<Product> addProduct(@RequestBody Product product) {
        products.add(product);
        return new ResponseEntity<>(product, HttpStatus.CREATED);
    }

    @PutMapping("/{productId}")
    public ResponseEntity<Product> updateProduct(@PathVariable Long productId, @RequestBody Product productDetails) {
        for (Product p : products) {
            if (p.getProductId().equals(productId)) {
                p.setName(productDetails.getName());
                p.setDescription(productDetails.getDescription());
                p.setPrice(productDetails.getPrice());
                p.setCategory(productDetails.getCategory());
                p.setStockQuantity(productDetails.getStockQuantity());
                p.setBrand(productDetails.getBrand());
                return ResponseEntity.ok(p);
            }
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    @PatchMapping("/{productId}/stock")
    public ResponseEntity<Product> updateStock(@PathVariable Long productId, @RequestParam int quantity) {
        for (Product p : products) {
            if (p.getProductId().equals(productId)) {
                p.setStockQuantity(quantity);
                return ResponseEntity.ok(p);
            }
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    @DeleteMapping("/{productId}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long productId) {
        boolean removed = products.removeIf(p -> p.getProductId().equals(productId));
        return removed ? ResponseEntity.status(HttpStatus.NO_CONTENT).build()
                : ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }
}
