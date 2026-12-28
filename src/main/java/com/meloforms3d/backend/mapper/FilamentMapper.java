package com.meloforms3d.backend.mapper;

import com.meloforms3d.backend.dto.FilamentRequest;
import com.meloforms3d.backend.dto.FilamentResponse;
import com.meloforms3d.backend.dto.FilamentSummaryResponse;
import com.meloforms3d.backend.entity.Filament;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface FilamentMapper {

    @Mapping(target = "id", ignore = true)
    Filament toEntity(FilamentRequest request);

    @Mapping(target = "id", ignore = true)
    void updateEntity(FilamentRequest request, @MappingTarget Filament filament);

    FilamentResponse toResponse(Filament filament);

    FilamentSummaryResponse toSummaryResponse(Filament filament);
}