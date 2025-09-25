package com.api.delivery.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.api.delivery.models.RutaPaqueteModel;

@Repository
public interface IRutaPaqueteRepository extends JpaRepository<RutaPaqueteModel, Long> {
}