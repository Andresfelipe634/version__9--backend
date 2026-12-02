package com.terrabovino.backend.repository;

import com.terrabovino.backend.model.PrestamoReproductor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PrestamoReproductorRepository extends JpaRepository<PrestamoReproductor, Long> {
}
