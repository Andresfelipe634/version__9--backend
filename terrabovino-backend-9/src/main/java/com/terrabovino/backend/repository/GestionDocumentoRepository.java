package com.terrabovino.backend.repository;

import com.terrabovino.backend.model.GestionDocumento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GestionDocumentoRepository extends JpaRepository<GestionDocumento, Long> {
}
