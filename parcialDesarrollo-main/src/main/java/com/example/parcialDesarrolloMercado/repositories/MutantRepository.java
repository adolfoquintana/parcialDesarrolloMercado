package com.example.parcialDesarrolloMercado.repositories;

import com.example.parcialDesarrolloMercado.entities.Mutant;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface MutantRepository extends JpaRepository<Mutant, Long> {

    Optional<Mutant> findByDna(String dna);

    // Necesario para las estadísticas
    long countByIsMutant(boolean isMutant);
}


