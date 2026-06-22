package com.gestion.parc.service;

import com.gestion.parc.entity.Utilisateur;

import java.util.List;

public interface UtilisateurService {

    Utilisateur creer(Utilisateur utilisateur);

    Utilisateur modifier(Long id, Utilisateur utilisateur);

    void activerDesactiver(Long id, boolean actif);

    Utilisateur getById(Long id);

    List<Utilisateur> getAll();

    Utilisateur getByEmail(String email);
}