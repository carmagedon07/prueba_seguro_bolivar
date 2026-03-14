package com.prueba.api.controller;

import com.prueba.api.dto.PolizaResponse;
import com.prueba.api.dto.RiesgoResponse;
import com.prueba.api.model.EstadoPoliza;
import com.prueba.api.model.TipoPoliza;
import com.prueba.api.service.PolizaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/polizas")
public class PolizaController {

    private final PolizaService polizaService;

    public PolizaController(PolizaService polizaService) {
        this.polizaService = polizaService;
    }

    @GetMapping
    public ResponseEntity<List<PolizaResponse>> listar(@RequestParam(required = false) TipoPoliza tipo,
                                                        @RequestParam(required = false) EstadoPoliza estado) {
        return ResponseEntity.ok(polizaService.listarPolizas(Optional.ofNullable(tipo), Optional.ofNullable(estado)));
    }

    @GetMapping("/{id}/riesgos")
    public ResponseEntity<List<RiesgoResponse>> riesgos(@PathVariable Long id) {
        return ResponseEntity.ok(polizaService.listarRiesgosDePoliza(id));
    }

    @PostMapping("/{id}/renovar")
    public ResponseEntity<PolizaResponse> renovar(@PathVariable Long id) {
        return ResponseEntity.ok(polizaService.renovarPoliza(id));
    }

    @PostMapping("/{id}/cancelar")
    public ResponseEntity<PolizaResponse> cancelar(@PathVariable Long id) {
        return ResponseEntity.ok(polizaService.cancelarPoliza(id));
    }
}

