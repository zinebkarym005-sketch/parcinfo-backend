package com.gestion.parc.service.impl;

import com.gestion.parc.entity.Materiel;
import com.gestion.parc.entity.Mouvement;
import com.gestion.parc.entity.TypeAction;
import com.gestion.parc.entity.Utilisateur;
import com.gestion.parc.repository.MaterielRepository;
import com.gestion.parc.repository.MouvementRepository;
import com.gestion.parc.repository.UtilisateurRepository;
import com.gestion.parc.service.MouvementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MouvementServiceImpl implements MouvementService {

    @Autowired
    private MouvementRepository mouvementRepository;

    @Autowired
    private MaterielRepository materielRepository;

    @Autowired
    private UtilisateurRepository utilisateurRepository;

    @Override
    public void enregistrer(Long materielId, Long utilisateurId, TypeAction type, String description) {
        Mouvement mouvement = new Mouvement();

        if (materielId != null) {
            Materiel materiel = materielRepository.findById(materielId).orElse(null);
            mouvement.setMateriel(materiel);
        }

        if (utilisateurId != null) {
            Utilisateur utilisateur = utilisateurRepository.findById(utilisateurId).orElse(null);
            mouvement.setUtilisateur(utilisateur);
        }

        mouvement.setTypeAction(type);
        mouvement.setDescription(description);

        mouvementRepository.save(mouvement);
    }

    @Override
    public List<Mouvement> getAll() {
        return mouvementRepository.findAllByOrderByDateActionDesc();
    }

    @Override
    public List<Mouvement> getByMateriel(Long materielId) {
        return mouvementRepository.findByMaterielIdOrderByDateActionDesc(materielId);
    }
}