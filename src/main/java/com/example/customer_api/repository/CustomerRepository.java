package com.example.customer_api.repository;

import com.example.customer_api.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {
    
    // 1. Find by customer code (Unique identifier)
    Optional<Customer> findByCustomerCode(String customerCode);
    
    // 2. Find by email (Unique identifier)
    Optional<Customer> findByEmail(String email);
    
    // 3. Check if customer code exists (for validation)
    boolean existsByCustomerCode(String customerCode);
    
    // 4. Check if email exists (for validation)
    boolean existsByEmail(String email);
    
    // 5. Find by status (e.g., "ACTIVE", "INACTIVE")
    List<Customer> findByStatus(String status);
}