package auca.ac.rw.restfullApiAssignment.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import auca.ac.rw.restfullApiAssignment.modal.Product;
import auca.ac.rw.restfullApiAssignment.repository.ProductRepository;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    @Autowired
    private ProductRepository proRepository;

    // Create
    public String saveProduct(Product product) {
        Boolean productExists = proRepository.existsById(product.getId());
        if (productExists) {
            return "Product already exists";
        } else {
            proRepository.save(product);
            return "Product saved successfully";
        }
    }

    // Read All
    public List<Product> getAllProducts() {
        return proRepository.findAll();
    }

    // Read One
    public Optional<Product> getProductById(Long id) {
        return proRepository.findById(id);
    }

    // Update
    public String updateProduct(Long id, Product productDetails) {
        Optional<Product> existingProduct = proRepository.findById(id);
        if (existingProduct.isPresent()) {
            Product product = existingProduct.get();
            product.setName(productDetails.getName());
            product.setDescription(productDetails.getDescription());
            product.setPrice(productDetails.getPrice());
            product.setCategory(productDetails.getCategory());
            product.setStockQuantity(productDetails.getStockQuantity());
            product.setBrand(productDetails.getBrand());

            proRepository.save(product);
            return "Product updated successfully";
        } else {
            return "Product not found";
        }
    }

    // Delete
    public String deleteProduct(Long id) {
        if (proRepository.existsById(id)) {
            proRepository.deleteById(id);
            return "Product deleted successfully";
        } else {
            return "Product not found";
        }
    }
}
