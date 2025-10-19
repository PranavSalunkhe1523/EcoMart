package com.example.demo.service;

import com.example.demo.entity.Category;
import com.example.demo.entity.Product;
import com.example.demo.entity.User;
import com.example.demo.repository.CategoryRepository;
import com.example.demo.repository.ProductRepository;
import com.example.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Collections;

@Service
public class UserDashServiceImpl implements UserDashService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private ProductRepository productRepository;

    @Override
    public User getUserByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    @Override
    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    @Override
    public List<Product> getAllProducts() {
        return productRepository.findAll();   // ✅ FIX: Return list instead of null
    }

    @Override
    public List<Product> getProductsByCategory(Long categoryId) {
        return productRepository.findByCategoryId(categoryId);
    }

    /** Dummy Orders – Replace with real OrderRepo later */
    @Override
    public Object getDummyOrdersForUser(User user) {
        return Collections.emptyList();
    }

    /** Dummy Cart – Replace with real CartRepo later */
    @Override
    public Object getDummyCartItems(User user) {
        return Collections.emptyList();
    }

    @Override
    public Double getDummyCartTotal(User user) {
        return 0.0;
    }
    
}
