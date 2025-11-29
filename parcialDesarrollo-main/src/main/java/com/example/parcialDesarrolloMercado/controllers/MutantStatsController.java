package com.example.parcialDesarrolloMercado.controllers;

import com.example.parcialDesarrolloMercado.dto.MutantStatsDTO;
import com.example.parcialDesarrolloMercado.services.MutantStatsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/api")
public class MutantStatsController {

    @Autowired
    MutantStatsService mutantStatsService;

    @GetMapping("/stats")
    public ResponseEntity<MutantStatsDTO> getMutantStats() {
        return ResponseEntity.ok(mutantStatsService.getMutantStats());
    }
}

