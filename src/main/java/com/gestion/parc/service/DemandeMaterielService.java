package com.gestion.parc.service;

import com.gestion.parc.entity.DemandeMateriel;
import com.gestion.parc.entity.StatutDemande;

import java.util.List;

public interface DemandeMaterielService {

    DemandeMateriel creerDemande(Long materielId, Long demandeurId, String motif);

    DemandeMateriel valider(Long demandeId, Long traiteParId, Long salleId, Long serviceId);

    DemandeMateriel refuser(Long demandeId, Long traiteParId, String commentaireRefus);

    List<DemandeMateriel> getByDemandeur(Long demandeurId);

    List<DemandeMateriel> getEnAttente();

    List<DemandeMateriel> getAll();
}