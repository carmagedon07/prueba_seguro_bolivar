package com.prueba.api.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.Map;

@RestController
@RequestMapping("/core-mock")
public class CoreMockController {

    private static final Logger log = LoggerFactory.getLogger(CoreMockController.class);

    private final List<Map<String, Object>> eventos = new CopyOnWriteArrayList<>();

    @PostMapping("/evento")
    public ResponseEntity<Void> recibirEvento(@RequestBody Map<String, Object> payload) {
        Map<String, Object> evt = Map.of(
                "evento", payload.get("evento"),
                "polizaId", payload.get("polizaId"),
                "timestamp", Instant.now().toString()
        );
        eventos.add(evt);
        log.info("Intento de envío al CORE: {}", evt);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/eventos")
    public ResponseEntity<List<Map<String, Object>>> listar() {
        return ResponseEntity.ok(eventos);
    }
}
