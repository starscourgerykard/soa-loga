package com.api.delivery.controllers;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.api.delivery.models.PaqueteModel;
import com.api.delivery.services.PaqueteService;

@RestController
@RequestMapping("/api/paquetes")
public class PaqueteController {

    @Autowired
    private PaqueteService paqueteService;

    @GetMapping
    public List<PaqueteModel> getAllPaquetes() {
        return paqueteService.getAllPaquetes();
    }

    @GetMapping("/{id}")
    public ResponseEntity<PaqueteModel> getPaqueteById(@PathVariable Long id) {
        Optional<PaqueteModel> paquete = paqueteService.getPaqueteById(id);
        return paquete.map(ResponseEntity::ok)
                     .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<PaqueteModel> createPaquete(@RequestBody PaqueteModel paquete) {
        try {
            PaqueteModel savedPaquete = paqueteService.savePaquete(paquete);
            return ResponseEntity.ok(savedPaquete);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<PaqueteModel> updatePaquete(@PathVariable Long id, 
                                                     @RequestBody PaqueteModel paquete) {
        try {
            PaqueteModel updatedPaquete = paqueteService.updatePaquete(id, paquete);
            return ResponseEntity.ok(updatedPaquete);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deletePaquete(@PathVariable Long id) {
        boolean deleted = paqueteService.deletePaquete(id);
        if (deleted) {
            return ResponseEntity.ok("Paquete eliminado exitosamente");
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/estado/{estado}")
    public List<PaqueteModel> getPaquetesByEstado(@PathVariable String estado) {
        return paqueteService.getPaquetesByEstado(estado);
    }

    @PutMapping("/{id}/estado")
    public ResponseEntity<PaqueteModel> updateEstadoPaquete(@PathVariable Long id, 
                                                           @RequestParam String estado) {
        try {
            PaqueteModel paquete = paqueteService.updateEstadoPaquete(id, estado);
            return ResponseEntity.ok(paquete);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
