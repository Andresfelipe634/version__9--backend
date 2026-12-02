package com.terrabovino.backend.repository;

import com.terrabovino.backend.model.ControlFertilidad;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ControlFertilidadRepository extends JpaRepository<ControlFertilidad, Long> {
}
