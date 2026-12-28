package com.meloforms3d.backend.controller;

import com.meloforms3d.backend.dto.ProductPublicResponse;
import com.meloforms3d.backend.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @GetMapping
    public List<ProductPublicResponse> findAll() {
        return productService.findAllPublic();
    }

    @GetMapping("/{id}")
    public ProductPublicResponse findById(@PathVariable Long id) {
        return productService.findPublicById(id);
    }
}