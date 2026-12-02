package com.terrabovino.backend.repository;

import com.terrabovino.backend.model.Destete;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DesteteRepository extends JpaRepository<Destete, Long> {
}
