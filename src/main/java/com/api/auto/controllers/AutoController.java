package com.api.auto.controllers;

import java.util.ArrayList;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.api.auto.models.AutoModel;
import com.api.auto.services.AutoServices;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import org.springframework.web.bind.annotation.PutMapping;






@RestController
@RequestMapping("/auto")
public class AutoController {

    @Autowired
    private AutoServices autoService;

    @GetMapping
    public ArrayList<AutoModel> getAutos(){
        return this.autoService.getAutos();
    }

    @PostMapping 
    public AutoModel saveAuto(@RequestBody AutoModel automodel){
        return this.autoService.saveAuto(automodel);
    }

    @GetMapping(path = "/{id}")
    public Optional<AutoModel> getAutoById(@PathVariable Long id){
        return this.autoService.getAutoById((id));
    }

    @PutMapping(path = "/{id}")
    public AutoModel updatAutoModelById(@RequestBody AutoModel request, @PathVariable("id") Long id){
        return this.autoService.updateAutoById(request, id);
    }

    @DeleteMapping(path = "/{id}")
    public String deleteAutoById(@PathVariable("id") Long id){
        boolean ok = this.autoService.deleteAuto(id);

        if (ok){
            return "Auto eliminado";

        
        }else{
            return "Auto no eliminado";
        }
    }
    
    
    
    
    
    
}
