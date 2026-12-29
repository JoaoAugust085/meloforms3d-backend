package com.meloforms3d.backend.service;

import com.meloforms3d.backend.dto.ProductAdminResponse;
import com.meloforms3d.backend.dto.ProductPublicResponse;
import com.meloforms3d.backend.dto.ProductRequest;
import com.meloforms3d.backend.entity.Filament;
import com.meloforms3d.backend.entity.Product;
import com.meloforms3d.backend.entity.ProductImage;
import com.meloforms3d.backend.mapper.ProductMapper;
import com.meloforms3d.backend.repository.FilamentRepository;
import com.meloforms3d.backend.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class ProductService {

    private static final int MAX_IMAGES = 5;

    private final ProductRepository productRepository;
    private final FilamentRepository filamentRepository;
    private final ProductMapper productMapper;
    private final ImageStorageService imageStorageService;

    @Transactional(readOnly = true)
    public List<ProductPublicResponse> findAllPublic() {
        return productRepository.findByActiveTrueAndImagesIsNotEmptyOrderByCreatedAtDesc().stream()
                .map(productMapper::toPublicResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public ProductPublicResponse findPublicById(Long id) {
        Product product = getProduct(id);
        if (!product.getActive() || product.getImages().isEmpty()) {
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
        Product product = getProduct(id);
        List<String> fileNames = product.getImages().stream()
                .map(ProductImage::getImagePath)
                .toList();
        productRepository.delete(product);
        productRepository.flush();
        fileNames.forEach(imageStorageService::delete);
    }

    @Transactional
    public ProductAdminResponse addImages(Long id, List<MultipartFile> files) {
        Product product = getProduct(id);
        List<ProductImage> images = product.getImages();
        if (images.size() + files.size() > MAX_IMAGES) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "A product can have at most 5 images");
        }
        for (MultipartFile file : files) {
            ProductImage image = new ProductImage();
            image.setProduct(product);
            image.setImagePath(imageStorageService.save(file));
            image.setDisplayOrder(images.size() + 1);
            images.add(image);
        }
        productRepository.flush();
        return productMapper.toAdminResponse(product);
    }

    @Transactional
    public ProductAdminResponse deleteImage(Long id, Long imageId) {
        Product product = getProduct(id);
        List<ProductImage> images = product.getImages();
        ProductImage image = images.stream()
                .filter(item -> item.getId().equals(imageId))
                .findFirst()
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Image not found"));
        if (images.size() == 1) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "A product must have at least 1 image");
        }
        images.remove(image);
        for (int i = 0; i < images.size(); i++) {
            images.get(i).setDisplayOrder(i + 1);
        }
        productRepository.flush();
        imageStorageService.delete(image.getImagePath());
        return productMapper.toAdminResponse(product);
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