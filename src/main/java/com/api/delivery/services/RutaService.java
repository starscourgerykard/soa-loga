package com.api.delivery.services;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.api.delivery.models.RutaModel;
import com.api.delivery.models.EstadoRuta;
import com.api.delivery.repositories.IRutaRepository;
import com.api.delivery.repositories.IRepartidorRepository;

@Service
public class RutaService {

    @Autowired
    private IRutaRepository rutaRepository;

    @Autowired
    private IRepartidorRepository repartidorRepository;

    public List<RutaModel> getAllRutas() {
        return rutaRepository.findAll();
    }

    public Optional<RutaModel> getRutaById(Long id) {
        return rutaRepository.findById(id);
    }

    public RutaModel saveRuta(RutaModel ruta) {
        if (ruta.getRepartidor() != null && ruta.getRepartidor().getId() != null) {
            repartidorRepository.findById(ruta.getRepartidor().getId())
                .orElseThrow(() -> new RuntimeException("Repartidor no encontrado"));
        }
        return rutaRepository.save(ruta);
    }

    public RutaModel updateRuta(Long id, RutaModel rutaDetails) {
        RutaModel ruta = rutaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ruta no encontrada con id: " + id));

        ruta.setFecha(rutaDetails.getFecha());
        ruta.setEstado(rutaDetails.getEstado());
        ruta.setKmEstimados(rutaDetails.getKmEstimados());
        
        if (rutaDetails.getRepartidor() != null) {
            ruta.setRepartidor(rutaDetails.getRepartidor());
        }

        return rutaRepository.save(ruta);
    }

    public boolean deleteRuta(Long id) {
        try {
            rutaRepository.deleteById(id);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public List<RutaModel> getRutasByEstado(String estado) {
        EstadoRuta estadoRuta = EstadoRuta.valueOf(estado.toUpperCase());
        return rutaRepository.findAll().stream()
                .filter(r -> r.getEstado().equals(estadoRuta))
                .collect(Collectors.toList());
    }

    public RutaModel updateEstadoRuta(Long id, String estado) {
        RutaModel ruta = rutaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ruta no encontrada con id: " + id));
        
        EstadoRuta nuevoEstado = EstadoRuta.valueOf(estado.toUpperCase());
        ruta.setEstado(nuevoEstado);
        
        return rutaRepository.save(ruta);
    }
}