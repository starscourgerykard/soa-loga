package com.api.auto.services;

import java.util.ArrayList;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.api.auto.models.AutoModel;
import com.api.auto.repositories.IAutoRepository;

@Repository
public class AutoServices {

    @Autowired
    IAutoRepository autoRepository;

    public ArrayList<AutoModel> getAutos(){
        return (ArrayList<AutoModel>) autoRepository.findAll();

    }

    public AutoModel saveAuto(AutoModel auto){
        return autoRepository.save(auto);


    }

    public Optional<AutoModel> getAutoById(Long id){
        return autoRepository.findById(id);

    }

    public AutoModel updateAutoById(AutoModel request, Long id){
        AutoModel autommModel = autoRepository.findById(id).get();

        autommModel.setModelo(request.getModelo());
        autommModel.setMarca(request.getMarca());
        autoRepository.save(autommModel);

        return autommModel;
    }

    public Boolean deleteAuto (Long id){
        try {
            autoRepository.deleteById(id);
            return true;

        } catch (Exception e) {
            return false;
        }
    }
    
}
