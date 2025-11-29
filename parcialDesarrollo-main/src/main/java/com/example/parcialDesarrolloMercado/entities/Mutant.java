
package com.example.parcialDesarrolloMercado.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "mutant")
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Mutant {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(name = "dna_sequence", nullable = false, unique = true, length = 1000)
    private String dna;

    @Column(name = "is_mutant")
    private boolean isMutant;

}
