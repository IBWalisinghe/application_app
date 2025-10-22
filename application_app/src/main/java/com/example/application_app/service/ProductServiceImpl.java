package com.example.application_app.service;

import com.example.application_app.dto.ProductDTO;
import com.example.application_app.entity.Product;
import com.example.application_app.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductRepository productRepository;

    @Override
    public Product addProduct(ProductDTO productDTO) {
        Product product = new Product();
        product.setProductName(productDTO.getProductName());
        product.setCategory(productDTO.getCategory());
        product.setPrice(productDTO.getPrice());
        product.setQuantity(productDTO.getQuantity());
        return productRepository.save(product);
    }

    @Override
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    @Override
    public List<Product> searchProducts(String category) {
        return productRepository.findByCategoryIgnoreCase(category);
    }

    @Override
    public void deleteProductByName(String name) {
        productRepository.findByProductNameIgnoreCase(name)
                .ifPresent(product -> productRepository.delete(product));
    }
}