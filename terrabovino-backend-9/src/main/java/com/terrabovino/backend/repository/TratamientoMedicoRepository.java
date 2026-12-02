package com.terrabovino.backend.repository;

import com.terrabovino.backend.model.TratamientoMedico;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TratamientoMedicoRepository extends JpaRepository<TratamientoMedico, Long> {
}
