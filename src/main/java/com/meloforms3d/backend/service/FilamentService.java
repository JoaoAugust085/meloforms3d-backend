package com.meloforms3d.backend.service;

import com.meloforms3d.backend.dto.FilamentRequest;
import com.meloforms3d.backend.dto.FilamentResponse;
import com.meloforms3d.backend.entity.Filament;
import com.meloforms3d.backend.mapper.FilamentMapper;
import com.meloforms3d.backend.repository.FilamentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FilamentService {

    private final FilamentRepository filamentRepository;
    private final FilamentMapper filamentMapper;

    @Transactional(readOnly = true)
    public List<FilamentResponse> findAll() {
        return filamentRepository.findAll().stream()
                .map(filamentMapper::toResponse)
                .toList();
    }

    @Transactional
    public FilamentResponse create(FilamentRequest request) {
        Filament filament = filamentMapper.toEntity(request);
        return filamentMapper.toResponse(filamentRepository.save(filament));
    }

    @Transactional
    public FilamentResponse update(Long id, FilamentRequest request) {
        Filament filament = getFilament(id);
        filamentMapper.updateEntity(request, filament);
        return filamentMapper.toResponse(filament);
    }

    @Transactional
    public void delete(Long id) {
        filamentRepository.delete(getFilament(id));
    }

    private Filament getFilament(Long id) {
        return filamentRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Filament not found"));
    }
}