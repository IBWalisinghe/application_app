package com.example.application_app.service;

import com.example.application_app.dto.ProductDTO;
import com.example.application_app.entity.Product;
import java.util.List;

public interface ProductService {
    Product addProduct(ProductDTO productDTO);
    List<Product> getAllProducts();
    List<Product> searchProducts(String category);
    void deleteProductByName(String name);
}