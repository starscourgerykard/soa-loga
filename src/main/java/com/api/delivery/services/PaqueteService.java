package com.api.delivery.services;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.api.delivery.models.PaqueteModel;
import com.api.delivery.models.EstadoPaquete;
import com.api.delivery.repositories.IPaqueteRepository;
import com.api.delivery.repositories.IClienteRepository;

@Service
public class PaqueteService {

    @Autowired
    private IPaqueteRepository paqueteRepository;

    @Autowired
    private IClienteRepository clienteRepository;

    public List<PaqueteModel> getAllPaquetes() {
        return paqueteRepository.findAll();
    }

    public Optional<PaqueteModel> getPaqueteById(Long id) {
        return paqueteRepository.findById(id);
    }

    public PaqueteModel savePaquete(PaqueteModel paquete) {
        if (paquete.getCliente() != null && paquete.getCliente().getId() != null) {
            clienteRepository.findById(paquete.getCliente().getId())
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));
        }
        return paqueteRepository.save(paquete);
    }

    public PaqueteModel updatePaquete(Long id, PaqueteModel paqueteDetails) {
        PaqueteModel paquete = paqueteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Paquete no encontrado con id: " + id));

        paquete.setDescripcion(paqueteDetails.getDescripcion());
        paquete.setPesoKg(paqueteDetails.getPesoKg());
        paquete.setEstado(paqueteDetails.getEstado());
        paquete.setFechaEntregaEstimada(paqueteDetails.getFechaEntregaEstimada());
        
        if (paqueteDetails.getCliente() != null) {
            paquete.setCliente(paqueteDetails.getCliente());
        }

        return paqueteRepository.save(paquete);
    }

    public boolean deletePaquete(Long id) {
        try {
            paqueteRepository.deleteById(id);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public List<PaqueteModel> getPaquetesByEstado(String estado) {
        EstadoPaquete estadoPaquete = EstadoPaquete.valueOf(estado.toUpperCase());
        return paqueteRepository.findAll().stream()
                .filter(p -> p.getEstado().equals(estadoPaquete))
                .collect(Collectors.toList());
    }

    public PaqueteModel updateEstadoPaquete(Long id, String estado) {
        PaqueteModel paquete = paqueteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Paquete no encontrado con id: " + id));
        
        EstadoPaquete nuevoEstado = EstadoPaquete.valueOf(estado.toUpperCase());
        paquete.setEstado(nuevoEstado);
        
        return paqueteRepository.save(paquete);
    }
}
