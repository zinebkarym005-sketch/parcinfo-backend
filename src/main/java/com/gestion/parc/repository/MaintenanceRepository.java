package com.gestion.parc.repository;

import com.gestion.parc.entity.Maintenance;
import com.gestion.parc.entity.StatutMaintenance;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MaintenanceRepository extends JpaRepository<Maintenance, Long> {

    List<Maintenance> findByMaterielId(Long materielId);

    List<Maintenance> findByStatut(StatutMaintenance statut);

    List<Maintenance> findByTechnicienId(Long technicienId);
}