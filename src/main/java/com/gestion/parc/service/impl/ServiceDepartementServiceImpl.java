package com.gestion.parc.service.impl;

import com.gestion.parc.entity.ServiceDepartement;
import com.gestion.parc.repository.ServiceDepartementRepository;
import com.gestion.parc.service.ServiceDepartementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServiceDepartementServiceImpl implements ServiceDepartementService {

    @Autowired
    private ServiceDepartementRepository serviceDepartementRepository;

    @Override
    public ServiceDepartement creer(ServiceDepartement service) {
        return serviceDepartementRepository.save(service);
    }

    @Override
    public ServiceDepartement modifier(Long id, ServiceDepartement serviceModifie) {
        ServiceDepartement existant = getById(id);
        existant.setNom(serviceModifie.getNom());
        existant.setDescription(serviceModifie.getDescription());
        return serviceDepartementRepository.save(existant);
    }

    @Override
    public void supprimer(Long id) {
        serviceDepartementRepository.delete(getById(id));
    }

    @Override
    public ServiceDepartement getById(Long id) {
        return serviceDepartementRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Service non trouvé : " + id));
    }

    @Override
    public List<ServiceDepartement> getAll() {
        return serviceDepartementRepository.findAll();
    }
}