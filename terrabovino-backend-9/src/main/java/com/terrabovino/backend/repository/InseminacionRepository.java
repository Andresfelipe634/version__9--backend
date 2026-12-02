package com.terrabovino.backend.repository;

import com.terrabovino.backend.model.Inseminacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InseminacionRepository extends JpaRepository<Inseminacion, Long> {
}
