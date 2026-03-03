package com.debalabs.jira.repository;

import com.debalabs.jira.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface ProductRepository extends JpaRepository<Product, UUID> {
    Optional<Product> findByKey(String key);
    boolean existsByKey(String key);
}
