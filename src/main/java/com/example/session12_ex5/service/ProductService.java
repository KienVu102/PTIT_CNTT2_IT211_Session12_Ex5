package com.example.session12_ex5.service;

import com.example.session12_ex5.model.Product;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class ProductService {
    private final List<Product> products = new CopyOnWriteArrayList<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public ProductService() {
        // Pre-populate with data to satisfy test cases
        addProduct(new Product(null, "iPhone 15 Pro", 1200.0, 50));
        addProduct(new Product(null, "Samsung Galaxy S24", 1000.0, 40));
    }

    public List<Product> getAll() {
        return products;
    }

    public Product getById(Long id) {
        return products.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));
    }

    public Product addProduct(Product product) {
        product.setId(idGenerator.getAndIncrement());
        products.add(product);
        return product;
    }

    public void deleteProduct(Long id) {
        Product product = getById(id);
        products.remove(product);
    }
}
