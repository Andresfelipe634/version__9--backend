package com.terrabovino.backend.repository;

import com.terrabovino.backend.model.CompraInsumo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CompraInsumoRepository extends JpaRepository<CompraInsumo, Long> {
}
