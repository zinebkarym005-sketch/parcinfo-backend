package com.gestion.parc.service.impl;

import com.gestion.parc.entity.Salle;
import com.gestion.parc.repository.SalleRepository;
import com.gestion.parc.repository.ServiceDepartementRepository;
import com.gestion.parc.service.SalleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SalleServiceImpl implements SalleService {

    @Autowired
    private SalleRepository salleRepository;

    @Autowired
    private ServiceDepartementRepository serviceDepartementRepository;

    @Override
    public Salle creer(Salle salle) {
        if (salle.getServiceDepartement() != null && salle.getServiceDepartement().getId() != null) {
            var service = serviceDepartementRepository.findById(salle.getServiceDepartement().getId())
                    .orElseThrow(() -> new RuntimeException("Service non trouvé"));
            salle.setServiceDepartement(service);
        }
        return salleRepository.save(salle);
    }

    @Override
    public Salle modifier(Long id, Salle salleModifiee) {
        Salle existante = getById(id);
        existante.setNom(salleModifiee.getNom());
        existante.setLocalisation(salleModifiee.getLocalisation());
        return salleRepository.save(existante);
    }

    @Override
    public void supprimer(Long id) {
        salleRepository.delete(getById(id));
    }

    @Override
    public Salle getById(Long id) {
        return salleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Salle non trouvée : " + id));
    }

    @Override
    public List<Salle> getAll() {
        return salleRepository.findAll();
    }
}