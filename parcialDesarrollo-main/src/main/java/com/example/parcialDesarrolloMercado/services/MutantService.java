
package com.example.parcialDesarrolloMercado.services;

import com.example.parcialDesarrolloMercado.entities.Mutant;
import com.example.parcialDesarrolloMercado.repositories.MutantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class MutantService {

    @Autowired
    private MutantRepository mutantRepository;

    // -----------------------------
    // Convertir arreglo a matriz
    // -----------------------------
    public char[][] makeMatrix(String[] dna) {
        int n = dna.length;
        char[][] matrix = new char[n][n];

        for (int i = 0; i < n; i++) {
            matrix[i] = dna[i].toCharArray();
        }
        return matrix;
    }

    // -----------------------------
    // Buscar secuencia mutante
    // -----------------------------
    public boolean searchMutantSequence(char[][] matrix, int x, int y, int dx, int dy) {
        int n = matrix.length;
        char letra = matrix[x][y];

        for (int i = 1; i < 4; i++) {
            x += dx;
            y += dy;

            // Validación de límites (NO circular)
            if (x < 0 || x >= n || y < 0 || y >= n) {
                return false;
            }

            if (matrix[x][y] != letra) {
                return false;
            }
        }
        return true;
    }

    // -----------------------------
    // Algoritmo principal
    // -----------------------------
    public boolean isMutant(String[] dna) {

        int n = dna.length;

        // Validaciones
        if (n == 0 || dna[0].isEmpty()) {
            throw new IllegalArgumentException("La cadena de ADN es vacía.");
        }

        for (String row : dna) {
            if (row.length() != n) {
                throw new IllegalArgumentException("La matriz debe ser NxN.");
            }
            for (char c : row.toCharArray()) {
                if ("ATCG".indexOf(c) == -1) {
                    throw new IllegalArgumentException("Caracter inválido. Solo A,T,C,G.");
                }
            }
        }

        char[][] matrix = makeMatrix(dna);

        int[][] directions = {
                {0, 1},   // Horizontal →
                {1, 0},   // Vertical ↓
                {1, 1},   // Diagonal ↘
                {1, -1}   // Diagonal ↙
        };

        boolean isMutant = false;

        for (int i = 0; i < n && !isMutant; i++) {
            for (int j = 0; j < n && !isMutant; j++) {
                for (int[] dir : directions) {
                    if (searchMutantSequence(matrix, i, j, dir[0], dir[1])) {
                        isMutant = true;
                        break;
                    }
                }
            }
        }

        // Guardar en BD sin duplicar
        saveIfNotExists(dna, isMutant);

        return isMutant;
    }

    // -----------------------------
    // Guardar en la BD sin duplicar
    // -----------------------------
    private void saveIfNotExists(String[] dna, boolean isMutant) {

        String dnaString = String.join(",", dna);

        Optional<Mutant> existing = mutantRepository.findByDna(dnaString);

        if (existing.isEmpty()) {
            Mutant mutant = new Mutant();
            mutant.setDna(dnaString);
            mutant.setMutant(isMutant);
            mutantRepository.save(mutant);
        }
    }
}
