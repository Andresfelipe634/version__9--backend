package com.terrabovino.backend.repository;

import com.terrabovino.backend.model.OtroProducto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OtroProductoRepository extends JpaRepository<OtroProducto, Long> {
}
