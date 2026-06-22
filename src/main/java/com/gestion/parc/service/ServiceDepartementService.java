package com.gestion.parc.service;

import com.gestion.parc.entity.ServiceDepartement;

import java.util.List;

public interface ServiceDepartementService {

    ServiceDepartement creer(ServiceDepartement service);

    ServiceDepartement modifier(Long id, ServiceDepartement service);

    void supprimer(Long id);

    ServiceDepartement getById(Long id);

    List<ServiceDepartement> getAll();
}