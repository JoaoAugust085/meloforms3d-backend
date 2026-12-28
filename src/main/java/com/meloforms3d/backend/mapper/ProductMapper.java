package com.meloforms3d.backend.mapper;

import com.meloforms3d.backend.dto.ProductAdminResponse;
import com.meloforms3d.backend.dto.ProductImageResponse;
import com.meloforms3d.backend.dto.ProductPublicResponse;
import com.meloforms3d.backend.dto.ProductRequest;
import com.meloforms3d.backend.entity.Product;
import com.meloforms3d.backend.entity.ProductImage;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring", uses = FilamentMapper.class)
public interface ProductMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "filaments", ignore = true)
    @Mapping(target = "images", ignore = true)
    Product toEntity(ProductRequest request);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "filaments", ignore = true)
    @Mapping(target = "images", ignore = true)
    void updateEntity(ProductRequest request, @MappingTarget Product product);

    @Mapping(target = "imageUrls", source = "images")
    ProductPublicResponse toPublicResponse(Product product);

    ProductAdminResponse toAdminResponse(Product product);

    default ProductImageResponse toImageResponse(ProductImage image) {
        return new ProductImageResponse(image.getId(), toImageUrl(image), image.getDisplayOrder());
    }

    default String toImageUrl(ProductImage image) {
        return "/uploads/" + image.getImagePath();
    }
}