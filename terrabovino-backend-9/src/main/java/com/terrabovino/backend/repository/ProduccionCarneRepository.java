package com.terrabovino.backend.repository;

import com.terrabovino.backend.model.ProduccionCarne;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProduccionCarneRepository extends JpaRepository<ProduccionCarne, Long> {
}
