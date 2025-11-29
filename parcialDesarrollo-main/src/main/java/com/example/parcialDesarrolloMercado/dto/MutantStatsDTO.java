package com.example.parcialDesarrolloMercado.dto;

public class MutantStatsDTO {
    private long countMutantDna;
    private long countHumanDna;
    private double ratio;

    public MutantStatsDTO(long countMutantDna, long countHumanDna, double ratio) {
        this.countMutantDna = countMutantDna;
        this.countHumanDna = countHumanDna;
        this.ratio = ratio;
    }

    public long getCountMutantDna() { return countMutantDna; }
    public long getCountHumanDna() { return countHumanDna; }
    public double getRatio() { return ratio; }
}
