package com.terrabovino.backend.repository;

import com.terrabovino.backend.model.Mortalidad;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MortalidadRepository extends JpaRepository<Mortalidad, Long> {
}
