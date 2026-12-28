package com.meloforms3d.backend.service;

import com.meloforms3d.backend.dto.ProductAdminResponse;
import com.meloforms3d.backend.dto.ProductPublicResponse;
import com.meloforms3d.backend.dto.ProductRequest;
import com.meloforms3d.backend.entity.Filament;
import com.meloforms3d.backend.entity.Product;
import com.meloforms3d.backend.mapper.ProductMapper;
import com.meloforms3d.backend.repository.FilamentRepository;
import com.meloforms3d.backend.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;
    private final FilamentRepository filamentRepository;
    private final ProductMapper productMapper;

    @Transactional(readOnly = true)
    public List<ProductPublicResponse> findAllPublic() {
        return productRepository.findByActiveTrueOrderByCreatedAtDesc().stream()
                .map(productMapper::toPublicResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public ProductPublicResponse findPublicById(Long id) {
        Product product = getProduct(id);
        if (!product.getActive()) {
            throw productNotFound();
        }
        return productMapper.toPublicResponse(product);
    }

    @Transactional(readOnly = true)
    public List<ProductAdminResponse> findAllAdmin() {
        return productRepository.findAll(Sort.by(Sort.Direction.DESC, "createdAt")).stream()
                .map(productMapper::toAdminResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public ProductAdminResponse findAdminById(Long id) {
        return productMapper.toAdminResponse(getProduct(id));
    }

    @Transactional
    public ProductAdminResponse create(ProductRequest request) {
        Product product = productMapper.toEntity(request);
        product.setFilaments(getFilaments(request.filamentIds()));
        return productMapper.toAdminResponse(productRepository.save(product));
    }

    @Transactional
    public ProductAdminResponse update(Long id, ProductRequest request) {
        Product product = getProduct(id);
        productMapper.updateEntity(request, product);
        product.setFilaments(getFilaments(request.filamentIds()));
        return productMapper.toAdminResponse(product);
    }

    @Transactional
    public void delete(Long id) {
        productRepository.delete(getProduct(id));
    }

    private Product getProduct(Long id) {
        return productRepository.findById(id)
                .orElseThrow(this::productNotFound);
    }

    private Set<Filament> getFilaments(Set<Long> ids) {
        List<Filament> filaments = filamentRepository.findAllById(ids);
        if (filaments.size() != ids.size()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "One or more filaments do not exist");
        }
        return new HashSet<>(filaments);
    }

    private ResponseStatusException productNotFound() {
        return new ResponseStatusException(HttpStatus.NOT_FOUND, "Product not found");
    }
}