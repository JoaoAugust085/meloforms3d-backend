package com.meloforms3d.backend.controller;

import com.meloforms3d.backend.dto.FilamentRequest;
import com.meloforms3d.backend.dto.FilamentResponse;
import com.meloforms3d.backend.service.FilamentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/filaments")
@RequiredArgsConstructor
public class FilamentController {

    private final FilamentService filamentService;

    @GetMapping
    public List<FilamentResponse> findAll() {
        return filamentService.findAll();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public FilamentResponse create(@Valid @RequestBody FilamentRequest request) {
        return filamentService.create(request);
    }

    @PutMapping("/{id}")
    public FilamentResponse update(@PathVariable Long id, @Valid @RequestBody FilamentRequest request) {
        return filamentService.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        filamentService.delete(id);
    }
}