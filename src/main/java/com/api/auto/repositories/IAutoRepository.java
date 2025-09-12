package com.api.auto.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.api.auto.models.AutoModel;

@Repository
public interface IAutoRepository extends JpaRepository<AutoModel, Long>{
    
}
