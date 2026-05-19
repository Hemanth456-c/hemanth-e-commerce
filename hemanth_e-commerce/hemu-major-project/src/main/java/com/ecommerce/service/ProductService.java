package com.ecommerce.service;

import com.ecommerce.dao.ProductDao;
import com.ecommerce.model.Product;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    private final ProductDao productDao;

    public ProductService(ProductDao productDao) {
        this.productDao = productDao;
    }

    public List<Product> getAllProducts() {
        return productDao.findAll();
    }

    public Optional<Product> getProductById(Long id) {
        return productDao.findById(id);
    }

    public List<Product> searchProducts(String query, String category) {
        return productDao.search(query, category);
    }

    public List<String> getCategories() {
        return productDao.findAllCategories();
    }
}
