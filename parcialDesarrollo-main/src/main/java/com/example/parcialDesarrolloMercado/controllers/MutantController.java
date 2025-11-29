package com.example.parcialDesarrolloMercado.controllers;

import com.example.parcialDesarrolloMercado.dto.MutantRequest;
import com.example.parcialDesarrolloMercado.services.MutantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/api")
public class MutantController {

    @Autowired
    private MutantService mutantService;

    @PostMapping("/mutant")
    public ResponseEntity<?> checkMutant(@RequestBody MutantRequest mutantRequest) {
        boolean isMutant = mutantService.isMutant(mutantRequest.getDna());

        if (isMutant) {
            return ResponseEntity.ok("True");
        } else {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }
    }

    @GetMapping("/health")
    public ResponseEntity<?> health() {
        Map<String, Object> map = new HashMap<>();
        map.put("status", "UP");
        map.put("timestamp", LocalDateTime.now());
        return ResponseEntity.ok(map);
    }
}

