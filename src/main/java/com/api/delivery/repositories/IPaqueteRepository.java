package com.api.delivery.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.api.delivery.models.PaqueteModel;

@Repository
public interface IPaqueteRepository extends JpaRepository<PaqueteModel, Long> {
}
