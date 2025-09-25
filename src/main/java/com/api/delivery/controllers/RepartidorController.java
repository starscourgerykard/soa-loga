package com.api.delivery.controllers;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.api.delivery.models.RepartidorModel;
import com.api.delivery.services.RepartidorService;

@RestController
@RequestMapping("/api/repartidores")
public class RepartidorController {

    @Autowired
    private RepartidorService repartidorService;

    @GetMapping
    public List<RepartidorModel> getAllRepartidores() {
        return repartidorService.getAllRepartidores();
    }

    @GetMapping("/{id}")
    public ResponseEntity<RepartidorModel> getRepartidorById(@PathVariable Long id) {
        Optional<RepartidorModel> repartidor = repartidorService.getRepartidorById(id);
        return repartidor.map(ResponseEntity::ok)
                        .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public RepartidorModel createRepartidor(@RequestBody RepartidorModel repartidor) {
        return repartidorService.saveRepartidor(repartidor);
    }

    @PutMapping("/{id}")
    public ResponseEntity<RepartidorModel> updateRepartidor(@PathVariable Long id, 
                                                           @RequestBody RepartidorModel repartidor) {
        try {
            RepartidorModel updatedRepartidor = repartidorService.updateRepartidor(id, repartidor);
            return ResponseEntity.ok(updatedRepartidor);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteRepartidor(@PathVariable Long id) {
        boolean deleted = repartidorService.deleteRepartidor(id);
        if (deleted) {
            return ResponseEntity.ok("Repartidor eliminado exitosamente");
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/activos")
    public List<RepartidorModel> getRepartidoresActivos() {
        return repartidorService.getRepartidoresActivos();
    }

    @PutMapping("/{id}/desactivar")
    public ResponseEntity<RepartidorModel> desactivarRepartidor(@PathVariable Long id) {
        try {
            RepartidorModel repartidor = repartidorService.desactivarRepartidor(id);
            return ResponseEntity.ok(repartidor);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
