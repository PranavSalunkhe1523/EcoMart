package com.example.demo.repository;

import com.example.demo.entity.User;
import com.example.demo.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserDashRepository extends JpaRepository<User, Long> {
    
    // custom query for user by email
    User findByEmail(String email);
}
