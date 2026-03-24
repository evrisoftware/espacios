package com.evrisoftware.espacios.core.Fiesta;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FiestaRepository extends JpaRepository<Fiesta, Long> {
}
