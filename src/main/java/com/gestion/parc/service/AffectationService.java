package com.gestion.parc.service;

import com.gestion.parc.entity.Affectation;
import com.gestion.parc.entity.EtatMateriel;

import java.time.LocalDate;
import java.util.List;

public interface AffectationService {

    // Scénario 2 : Affecter un équipement
    Affectation affecter(Long materielId, Long beneficiaireId, Long responsableId,
                         Long serviceId, Long salleId, LocalDate dateAffectation);

    // Scénario 3 : Restituer un équipement
    Affectation restituer(Long affectationId, EtatMateriel etatRetour, String observations);

    Affectation getById(Long id);

    List<Affectation> getAll();

    List<Affectation> getByMateriel(Long materielId);

    List<Affectation> getByBeneficiaire(Long beneficiaireId);

    List<Affectation> getEnCours();
}