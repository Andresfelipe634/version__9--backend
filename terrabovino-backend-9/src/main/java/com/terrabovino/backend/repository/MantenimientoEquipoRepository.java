package com.terrabovino.backend.repository;

import com.terrabovino.backend.model.MantenimientoEquipo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MantenimientoEquipoRepository extends JpaRepository<MantenimientoEquipo, Long> {
}
