package com.prueba.api.controller;

import com.prueba.api.dto.RiesgoRequest;
import com.prueba.api.dto.RiesgoResponse;
import com.prueba.api.service.RiesgoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class RiesgoController {

    private final RiesgoService riesgoService;

    public RiesgoController(RiesgoService riesgoService) {
        this.riesgoService = riesgoService;
    }

    @PostMapping("/polizas/{id}/riesgos")
    public ResponseEntity<RiesgoResponse> agregarRiesgo(@PathVariable Long id, @RequestBody RiesgoRequest req) {
        return ResponseEntity.ok(riesgoService.agregarRiesgo(id, req));
    }

    @PostMapping("/riesgos/{id}/cancelar")
    public ResponseEntity<Void> cancelarRiesgo(@PathVariable Long id) {
        riesgoService.cancelarRiesgo(id);
        return ResponseEntity.ok().build();
    }
}

