package com.gestion.parc.service;

import com.gestion.parc.entity.EtatMateriel;
import com.gestion.parc.entity.Maintenance;
import com.gestion.parc.entity.StatutMaintenance;

import java.util.List;

public interface MaintenanceService {

    Maintenance declarerPanne(Long materielId, Long declareParId, String descriptionPanne);

    Maintenance assignerTechnicien(Long maintenanceId, Long technicienId);

    Maintenance cloturerMaintenance(Long maintenanceId, String diagnostic, String solution, EtatMateriel etatFinal);

    Maintenance getById(Long id);

    List<Maintenance> getAll();

    List<Maintenance> getByMateriel(Long materielId);

    List<Maintenance> getByStatut(StatutMaintenance statut);
}