package com.meloforms3d.backend.controller;

import com.meloforms3d.backend.dto.ProductAdminResponse;
import com.meloforms3d.backend.dto.ProductRequest;
import com.meloforms3d.backend.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/admin/products")
@RequiredArgsConstructor
public class AdminProductController {

    private final ProductService productService;

    @GetMapping
    public List<ProductAdminResponse> findAll() {
        return productService.findAllAdmin();
    }

    @GetMapping("/{id}")
    public ProductAdminResponse findById(@PathVariable Long id) {
        return productService.findAdminById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProductAdminResponse create(@Valid @RequestBody ProductRequest request) {
        return productService.create(request);
    }

    @PutMapping("/{id}")
    public ProductAdminResponse update(@PathVariable Long id, @Valid @RequestBody ProductRequest request) {
        return productService.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        productService.delete(id);
    }

    @PostMapping("/{id}/images")
    @ResponseStatus(HttpStatus.CREATED)
    public ProductAdminResponse addImages(@PathVariable Long id, @RequestParam List<MultipartFile> files) {
        return productService.addImages(id, files);
    }

    @DeleteMapping("/{id}/images/{imageId}")
    public ProductAdminResponse deleteImage(@PathVariable Long id, @PathVariable Long imageId) {
        return productService.deleteImage(id, imageId);
    }
}