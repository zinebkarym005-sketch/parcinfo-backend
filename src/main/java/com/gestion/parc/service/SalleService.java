package com.gestion.parc.service;

import com.gestion.parc.entity.Salle;

import java.util.List;

public interface SalleService {

    Salle creer(Salle salle);

    Salle modifier(Long id, Salle salle);

    void supprimer(Long id);

    Salle getById(Long id);

    List<Salle> getAll();
}