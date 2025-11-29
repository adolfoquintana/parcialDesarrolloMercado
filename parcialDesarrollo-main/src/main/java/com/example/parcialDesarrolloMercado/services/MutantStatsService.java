
package com.example.parcialDesarrolloMercado.services;

import com.example.parcialDesarrolloMercado.dto.MutantStatsDTO;
import com.example.parcialDesarrolloMercado.repositories.MutantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MutantStatsService {

    @Autowired
    private MutantRepository mutantRepository;

    public MutantStatsDTO getMutantStats() {

        long countMutant = mutantRepository.countByIsMutant(true);
        long countHuman = mutantRepository.countByIsMutant(false);

        double ratio = (countHuman == 0)
                ? (countMutant > 0 ? 1.0 : 0.0)
                : (double) countMutant / countHuman;

        return new MutantStatsDTO(countMutant, countHuman, ratio);
    }
}
