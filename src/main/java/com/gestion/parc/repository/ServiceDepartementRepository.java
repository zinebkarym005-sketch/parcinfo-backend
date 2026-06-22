package com.gestion.parc.repository;

import com.gestion.parc.entity.ServiceDepartement;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ServiceDepartementRepository extends JpaRepository<ServiceDepartement, Long> {
}