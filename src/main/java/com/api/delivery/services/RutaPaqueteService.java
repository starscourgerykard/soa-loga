package com.api.delivery.services;

import java.util.List;
import java.util.Optional;
import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.api.delivery.models.RutaPaqueteModel;
import com.api.delivery.repositories.IRutaPaqueteRepository;
import com.api.delivery.repositories.IRutaRepository;
import com.api.delivery.repositories.IPaqueteRepository;

@Service
public class RutaPaqueteService {

    @Autowired
    private IRutaPaqueteRepository rutaPaqueteRepository;

    @Autowired
    private IRutaRepository rutaRepository;

    @Autowired
    private IPaqueteRepository paqueteRepository;

    public List<RutaPaqueteModel> getAllRutaPaquetes() {
        return rutaPaqueteRepository.findAll();
    }

    public Optional<RutaPaqueteModel> getRutaPaqueteById(Long id) {
        return rutaPaqueteRepository.findById(id);
    }

    public RutaPaqueteModel saveRutaPaquete(RutaPaqueteModel rutaPaquete) {
        if (rutaPaquete.getRuta() != null && rutaPaquete.getRuta().getId() != null) {
            rutaRepository.findById(rutaPaquete.getRuta().getId())
                .orElseThrow(() -> new RuntimeException("Ruta no encontrada"));
        }
        if (rutaPaquete.getPaquete() != null && rutaPaquete.getPaquete().getId() != null) {
            paqueteRepository.findById(rutaPaquete.getPaquete().getId())
                .orElseThrow(() -> new RuntimeException("Paquete no encontrado"));
        }
        return rutaPaqueteRepository.save(rutaPaquete);
    }

    public RutaPaqueteModel updateRutaPaquete(Long id, RutaPaqueteModel rutaPaqueteDetails) {
        RutaPaqueteModel rutaPaquete = rutaPaqueteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("RutaPaquete no encontrado con id: " + id));

        rutaPaquete.setOrdenEntrega(rutaPaqueteDetails.getOrdenEntrega());
        rutaPaquete.setEntregado(rutaPaqueteDetails.getEntregado());
        rutaPaquete.setFechaEntrega(rutaPaqueteDetails.getFechaEntrega());

        return rutaPaqueteRepository.save(rutaPaquete);
    }

    public boolean deleteRutaPaquete(Long id) {
        try {
            rutaPaqueteRepository.deleteById(id);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public RutaPaqueteModel marcarComoEntregado(Long id) {
        RutaPaqueteModel rutaPaquete = rutaPaqueteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("RutaPaquete no encontrado con id: " + id));
        
        rutaPaquete.setEntregado(true);
        rutaPaquete.setFechaEntrega(LocalDateTime.now());
        
        return rutaPaqueteRepository.save(rutaPaquete);
    }
}