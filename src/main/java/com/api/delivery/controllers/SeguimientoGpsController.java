package com.api.delivery.controllers;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.api.delivery.models.SeguimientoGpsModel;
import com.api.delivery.services.SeguimientoGpsService;

@RestController
@RequestMapping("/api/seguimiento-gps")
public class SeguimientoGpsController {

    @Autowired
    private SeguimientoGpsService seguimientoGpsService;

    @GetMapping
    public List<SeguimientoGpsModel> getAllSeguimientos() {
        return seguimientoGpsService.getAllSeguimientos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<SeguimientoGpsModel> getSeguimientoById(@PathVariable Long id) {
        Optional<SeguimientoGpsModel> seguimiento = seguimientoGpsService.getSeguimientoById(id);
        return seguimiento.map(ResponseEntity::ok)
                         .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<SeguimientoGpsModel> createSeguimiento(@RequestBody SeguimientoGpsModel seguimiento) {
        try {
            SeguimientoGpsModel savedSeguimiento = seguimientoGpsService.saveSeguimiento(seguimiento);
            return ResponseEntity.ok(savedSeguimiento);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<SeguimientoGpsModel> updateSeguimiento(@PathVariable Long id, 
                                                               @RequestBody SeguimientoGpsModel seguimiento) {
        try {
            SeguimientoGpsModel updatedSeguimiento = seguimientoGpsService.updateSeguimiento(id, seguimiento);
            return ResponseEntity.ok(updatedSeguimiento);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteSeguimiento(@PathVariable Long id) {
        boolean deleted = seguimientoGpsService.deleteSeguimiento(id);
        if (deleted) {
            return ResponseEntity.ok("Seguimiento eliminado exitosamente");
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
