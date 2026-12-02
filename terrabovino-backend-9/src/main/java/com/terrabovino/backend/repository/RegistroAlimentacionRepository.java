package com.terrabovino.backend.repository;

import com.terrabovino.backend.model.RegistroAlimentacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RegistroAlimentacionRepository extends JpaRepository<RegistroAlimentacion, Long> {
}
