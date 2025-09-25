package com.api.delivery.controllers;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.api.delivery.models.RutaModel;
import com.api.delivery.services.RutaService;

@RestController
@RequestMapping("/api/rutas")
public class RutaController {

    @Autowired
    private RutaService rutaService;

    @GetMapping
    public List<RutaModel> getAllRutas() {
        return rutaService.getAllRutas();
    }

    @GetMapping("/{id}")
    public ResponseEntity<RutaModel> getRutaById(@PathVariable Long id) {
        Optional<RutaModel> ruta = rutaService.getRutaById(id);
        return ruta.map(ResponseEntity::ok)
                   .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<RutaModel> createRuta(@RequestBody RutaModel ruta) {
        try {
            RutaModel savedRuta = rutaService.saveRuta(ruta);
            return ResponseEntity.ok(savedRuta);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<RutaModel> updateRuta(@PathVariable Long id, 
                                               @RequestBody RutaModel ruta) {
        try {
            RutaModel updatedRuta = rutaService.updateRuta(id, ruta);
            return ResponseEntity.ok(updatedRuta);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteRuta(@PathVariable Long id) {
        boolean deleted = rutaService.deleteRuta(id);
        if (deleted) {
            return ResponseEntity.ok("Ruta eliminada exitosamente");
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/estado/{estado}")
    public List<RutaModel> getRutasByEstado(@PathVariable String estado) {
        return rutaService.getRutasByEstado(estado);
    }

    @PutMapping("/{id}/estado")
    public ResponseEntity<RutaModel> updateEstadoRuta(@PathVariable Long id, 
                                                     @RequestParam String estado) {
        try {
            RutaModel ruta = rutaService.updateEstadoRuta(id, estado);
            return ResponseEntity.ok(ruta);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}