package com.api.delivery.controllers;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.api.delivery.models.RutaPaqueteModel;
import com.api.delivery.services.RutaPaqueteService;

@RestController
@RequestMapping("/api/ruta-paquetes")
public class RutaPaqueteController {

    @Autowired
    private RutaPaqueteService rutaPaqueteService;

    @GetMapping
    public List<RutaPaqueteModel> getAllRutaPaquetes() {
        return rutaPaqueteService.getAllRutaPaquetes();
    }

    @GetMapping("/{id}")
    public ResponseEntity<RutaPaqueteModel> getRutaPaqueteById(@PathVariable Long id) {
        Optional<RutaPaqueteModel> rutaPaquete = rutaPaqueteService.getRutaPaqueteById(id);
        return rutaPaquete.map(ResponseEntity::ok)
                         .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<RutaPaqueteModel> createRutaPaquete(@RequestBody RutaPaqueteModel rutaPaquete) {
        try {
            RutaPaqueteModel savedRutaPaquete = rutaPaqueteService.saveRutaPaquete(rutaPaquete);
            return ResponseEntity.ok(savedRutaPaquete);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<RutaPaqueteModel> updateRutaPaquete(@PathVariable Long id, 
                                                             @RequestBody RutaPaqueteModel rutaPaquete) {
        try {
            RutaPaqueteModel updatedRutaPaquete = rutaPaqueteService.updateRutaPaquete(id, rutaPaquete);
            return ResponseEntity.ok(updatedRutaPaquete);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteRutaPaquete(@PathVariable Long id) {
        boolean deleted = rutaPaqueteService.deleteRutaPaquete(id);
        if (deleted) {
            return ResponseEntity.ok("RutaPaquete eliminado exitosamente");
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping("/{id}/entregar")
    public ResponseEntity<RutaPaqueteModel> marcarComoEntregado(@PathVariable Long id) {
        try {
            RutaPaqueteModel rutaPaquete = rutaPaqueteService.marcarComoEntregado(id);
            return ResponseEntity.ok(rutaPaquete);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}