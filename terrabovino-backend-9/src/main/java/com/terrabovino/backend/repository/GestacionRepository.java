package com.terrabovino.backend.repository;

import com.terrabovino.backend.model.Gestacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GestacionRepository extends JpaRepository<Gestacion, Long> {
}
