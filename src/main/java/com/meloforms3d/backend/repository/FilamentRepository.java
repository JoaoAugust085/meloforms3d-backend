package com.meloforms3d.backend.repository;

import com.meloforms3d.backend.entity.Filament;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FilamentRepository extends JpaRepository<Filament, Long> {
}