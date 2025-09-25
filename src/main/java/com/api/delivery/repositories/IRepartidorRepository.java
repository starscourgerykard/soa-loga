package com.api.delivery.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.api.delivery.models.RepartidorModel;

@Repository
public interface IRepartidorRepository extends JpaRepository<RepartidorModel, Long> {
}