package com.example.session12_ex5.service;

import com.example.session12_ex5.model.Product;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class ProductServiceTest {

    private ProductService productService;

    @BeforeEach
    public void setUp() {
        productService = new ProductService();
    }

    @Test
    public void testGetAll_hasData() {
        List<Product> products = productService.getAll();
        assertNotNull(products);
        assertFalse(products.isEmpty());
        assertTrue(products.size() >= 2);
    }

    @Test
    public void testGetById_found() {
        Product product = productService.getById(1L);
        assertNotNull(product);
        assertEquals(1L, product.getId());
        assertEquals("iPhone 15 Pro", product.getName());
    }

    @Test
    public void testGetById_notFound() {
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            productService.getById(999L);
        });
        assertEquals("Product not found with id: 999", exception.getMessage());
    }

    @Test
    public void testAddProduct_success() {
        Product newProduct = new Product(null, "iPad Air", 600.0, 15);
        Product savedProduct = productService.addProduct(newProduct);
        assertNotNull(savedProduct.getId());
        assertEquals("iPad Air", savedProduct.getName());
        assertEquals(600.0, savedProduct.getPrice());
        assertEquals(15, savedProduct.getQuantity());
    }

    @Test
    public void testDeleteProduct_success() {
        int initialSize = productService.getAll().size();
        productService.deleteProduct(1L);
        int finalSize = productService.getAll().size();
        assertEquals(initialSize - 1, finalSize);
        assertThrows(RuntimeException.class, () -> productService.getById(1L));
    }
}
