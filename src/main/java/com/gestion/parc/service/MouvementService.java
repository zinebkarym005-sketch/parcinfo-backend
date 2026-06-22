package com.gestion.parc.service;

import com.gestion.parc.entity.Mouvement;
import com.gestion.parc.entity.TypeAction;

import java.util.List;

public interface MouvementService {

    // Méthode utilitaire appelée depuis les autres services pour enregistrer une action
    void enregistrer(Long materielId, Long utilisateurId, TypeAction type, String description);

    List<Mouvement> getAll();

    List<Mouvement> getByMateriel(Long materielId);
}