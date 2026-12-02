package com.terrabovino.backend.repository;

import com.terrabovino.backend.model.Monta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MontaRepository extends JpaRepository<Monta, Long> {
}
