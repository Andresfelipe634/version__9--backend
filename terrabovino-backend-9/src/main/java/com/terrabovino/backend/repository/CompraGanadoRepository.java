package com.terrabovino.backend.repository;

import com.terrabovino.backend.model.CompraGanado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CompraGanadoRepository extends JpaRepository<CompraGanado, Long> {
}
