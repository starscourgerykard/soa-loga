package com.api.delivery.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.api.delivery.models.SeguimientoGpsModel;
import com.api.delivery.repositories.ISeguimientoGpsRepository;
import com.api.delivery.repositories.IRepartidorRepository;

@Service
public class SeguimientoGpsService {

    @Autowired
    private ISeguimientoGpsRepository seguimientoGpsRepository;

    @Autowired
    private IRepartidorRepository repartidorRepository;

    public List<SeguimientoGpsModel> getAllSeguimientos() {
        return seguimientoGpsRepository.findAll();
    }

    public Optional<SeguimientoGpsModel> getSeguimientoById(Long id) {
        return seguimientoGpsRepository.findById(id);
    }

    public SeguimientoGpsModel saveSeguimiento(SeguimientoGpsModel seguimiento) {
        if (seguimiento.getRepartidor() != null && seguimiento.getRepartidor().getId() != null) {
            repartidorRepository.findById(seguimiento.getRepartidor().getId())
                .orElseThrow(() -> new RuntimeException("Repartidor no encontrado"));
        }
        return seguimientoGpsRepository.save(seguimiento);
    }

    public SeguimientoGpsModel updateSeguimiento(Long id, SeguimientoGpsModel seguimientoDetails) {
        SeguimientoGpsModel seguimiento = seguimientoGpsRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Seguimiento no encontrado con id: " + id));

        seguimiento.setLatitud(seguimientoDetails.getLatitud());
        seguimiento.setLongitud(seguimientoDetails.getLongitud());
        seguimiento.setTimestamp(seguimientoDetails.getTimestamp());
        
        if (seguimientoDetails.getRepartidor() != null) {
            seguimiento.setRepartidor(seguimientoDetails.getRepartidor());
        }

        return seguimientoGpsRepository.save(seguimiento);
    }

    public boolean deleteSeguimiento(Long id) {
        try {
            seguimientoGpsRepository.deleteById(id);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
