package com.terrabovino.backend.repository;

import com.terrabovino.backend.model.AplicacionVitamina;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AplicacionVitaminaRepository extends JpaRepository<AplicacionVitamina, Long> {
}
