package com.meloforms3d.backend.repository;

import com.meloforms3d.backend.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {

    List<Product> findByActiveTrueAndImagesIsNotEmptyOrderByCreatedAtDesc();
}