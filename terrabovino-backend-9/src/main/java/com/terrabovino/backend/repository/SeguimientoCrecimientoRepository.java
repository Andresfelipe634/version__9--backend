package com.terrabovino.backend.repository;

import com.terrabovino.backend.model.SeguimientoCrecimiento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SeguimientoCrecimientoRepository extends JpaRepository<SeguimientoCrecimiento, Long> {
}
