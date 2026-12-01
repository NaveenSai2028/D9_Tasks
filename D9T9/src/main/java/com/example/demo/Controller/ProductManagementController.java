package com.example.demo.Controller;

import java.util.ArrayList;
import java.util.List;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/products")
public class ProductManagementController {

    private List<Product> products = new ArrayList<>();

    public ProductManagementController() {
        products.add(new Product(101, "Laptop", "Electronics", 55000.0));
        products.add(new Product(102, "Mobile", "Electronics", 22000.0));
    }

    @GetMapping
    public List<Product> getAllProducts() {
        return products;
    }

    @GetMapping("/{id}")
    public Product getProductById(@PathVariable int id) {
        for (Product p : products) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    @PostMapping
    public String addProduct(@RequestBody Product product) {
        products.add(product);
        return "Product added successfully: " + product.getName();
    }

    @PutMapping("/{id}")
    public String updateProduct(@PathVariable int id, @RequestBody Product updatedProduct) {
        for (Product p : products) {
            if (p.getId() == id) {
                p.setName(updatedProduct.getName());
                p.setCategory(updatedProduct.getCategory());
                p.setPrice(updatedProduct.getPrice());
                return "Product with ID " + id + " updated successfully";
            }
        }
        return "Product with ID " + id + " not found";
    }

    @DeleteMapping("/{id}")
    public String deleteProduct(@PathVariable int id) {
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getId() == id) {
                products.remove(i);
                return "Product with ID " + id + " deleted successfully";
            }
        }
        return "Product with ID " + id + " not found";
    }
}