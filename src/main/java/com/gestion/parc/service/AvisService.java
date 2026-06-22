package com.gestion.parc.service;

import com.gestion.parc.entity.Avis;

import java.util.List;
import java.util.Map;

public interface AvisService {

    Avis creer(Long affectationId, int note, String commentaire, String emailConnecte);

    List<Avis> getByMateriel(Long materielId);

    List<Avis> getAll();

    Map<String, Object> getMoyenneParMateriel(Long materielId);
}