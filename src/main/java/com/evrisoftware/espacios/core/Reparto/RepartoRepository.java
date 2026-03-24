package com.evrisoftware.espacios.core.Reparto;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface RepartoRepository extends JpaRepository<Reparto, Long> {
    List<Reparto> findByMesaId(Long mesaId);
}
