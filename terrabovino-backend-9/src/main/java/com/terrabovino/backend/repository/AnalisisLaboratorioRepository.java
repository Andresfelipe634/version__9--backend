package com.terrabovino.backend.repository;

import com.terrabovino.backend.model.AnalisisLaboratorio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AnalisisLaboratorioRepository extends JpaRepository<AnalisisLaboratorio, Long> {
}
