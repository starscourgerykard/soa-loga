package com.api.delivery.services;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.api.delivery.models.RepartidorModel;
import com.api.delivery.repositories.IRepartidorRepository;

@Service
public class RepartidorService {

    @Autowired
    private IRepartidorRepository repartidorRepository;

    public List<RepartidorModel> getAllRepartidores() {
        return repartidorRepository.findAll();
    }

    public Optional<RepartidorModel> getRepartidorById(Long id) {
        return repartidorRepository.findById(id);
    }

    public RepartidorModel saveRepartidor(RepartidorModel repartidor) {
        return repartidorRepository.save(repartidor);
    }

    public RepartidorModel updateRepartidor(Long id, RepartidorModel repartidorDetails) {
        RepartidorModel repartidor = repartidorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Repartidor no encontrado con id: " + id));

        repartidor.setNombre(repartidorDetails.getNombre());
        repartidor.setTelefono(repartidorDetails.getTelefono());
        repartidor.setVehiculo(repartidorDetails.getVehiculo());
        repartidor.setPlacaVehiculo(repartidorDetails.getPlacaVehiculo());
        repartidor.setActivo(repartidorDetails.getActivo());

        return repartidorRepository.save(repartidor);
    }

    public boolean deleteRepartidor(Long id) {
        try {
            repartidorRepository.deleteById(id);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public List<RepartidorModel> getRepartidoresActivos() {
        return repartidorRepository.findAll().stream()
                .filter(RepartidorModel::getActivo)
                .collect(Collectors.toList());
    }

    public RepartidorModel desactivarRepartidor(Long id) {
        RepartidorModel repartidor = repartidorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Repartidor no encontrado con id: " + id));
        
        repartidor.setActivo(false);
        return repartidorRepository.save(repartidor);
    }
}
