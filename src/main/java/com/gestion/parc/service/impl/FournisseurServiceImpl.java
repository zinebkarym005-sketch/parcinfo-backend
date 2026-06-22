package com.gestion.parc.service.impl;

import com.gestion.parc.entity.Fournisseur;
import com.gestion.parc.repository.FournisseurRepository;
import com.gestion.parc.service.FournisseurService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FournisseurServiceImpl implements FournisseurService {

    @Autowired
    private FournisseurRepository fournisseurRepository;

    @Override
    public Fournisseur creer(Fournisseur fournisseur) {
        return fournisseurRepository.save(fournisseur);
    }

    @Override
    public Fournisseur modifier(Long id, Fournisseur fournisseurModifie) {
        Fournisseur existant = getById(id);
        existant.setNom(fournisseurModifie.getNom());
        existant.setContact(fournisseurModifie.getContact());
        existant.setTelephone(fournisseurModifie.getTelephone());
        existant.setEmail(fournisseurModifie.getEmail());
        existant.setAdresse(fournisseurModifie.getAdresse());
        return fournisseurRepository.save(existant);
    }

    @Override
    public void supprimer(Long id) {
        fournisseurRepository.delete(getById(id));
    }

    @Override
    public Fournisseur getById(Long id) {
        return fournisseurRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Fournisseur non trouvé : " + id));
    }

    @Override
    public List<Fournisseur> getAll() {
        return fournisseurRepository.findAll();
    }
}