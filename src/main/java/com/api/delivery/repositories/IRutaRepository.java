package com.api.delivery.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.api.delivery.models.RutaModel;

@Repository
public interface IRutaRepository extends JpaRepository<RutaModel, Long> {
}