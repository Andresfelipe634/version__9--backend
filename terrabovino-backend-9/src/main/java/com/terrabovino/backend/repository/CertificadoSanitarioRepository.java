package com.terrabovino.backend.repository;

import com.terrabovino.backend.model.CertificadoSanitario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CertificadoSanitarioRepository extends JpaRepository<CertificadoSanitario, Long> {
}
