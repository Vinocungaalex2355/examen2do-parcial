package com.andesfin.simulaciones.controller;

import com.andesfin.simulaciones.dto.SimulacionRequest;
import com.andesfin.simulaciones.dto.SimulacionResponse;
import com.andesfin.simulaciones.service.SimulacionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/simulaciones")
public class SimulacionController {

    private final SimulacionService simulacionService;

    public SimulacionController(SimulacionService simulacionService) {
        this.simulacionService = simulacionService;
    }

    @PostMapping
    public ResponseEntity<SimulacionResponse> crear(@RequestBody SimulacionRequest request) {
        return ResponseEntity.ok(simulacionService.crearSimulacion(request));
    }
}
