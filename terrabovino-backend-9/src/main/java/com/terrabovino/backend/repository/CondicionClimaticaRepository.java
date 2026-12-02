package com.terrabovino.backend.repository;

import com.terrabovino.backend.model.CondicionClimatica;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CondicionClimaticaRepository extends JpaRepository<CondicionClimatica, Long> {
}
