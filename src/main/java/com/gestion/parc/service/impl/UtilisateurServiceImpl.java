package com.gestion.parc.service.impl;

import com.gestion.parc.entity.Utilisateur;
import com.gestion.parc.repository.UtilisateurRepository;
import com.gestion.parc.service.UtilisateurService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UtilisateurServiceImpl implements UtilisateurService {

    @Autowired
    private UtilisateurRepository utilisateurRepository;

    @Override
    public Utilisateur creer(Utilisateur utilisateur) {
        // Vérifie que l'email n'est pas déjà utilisé
        if (utilisateurRepository.findByEmail(utilisateur.getEmail()).isPresent()) {
            throw new RuntimeException("Cet email est déjà utilisé : " + utilisateur.getEmail());
        }
        utilisateur.setActif(true);
        return utilisateurRepository.save(utilisateur);
    }

    @Override
    public Utilisateur modifier(Long id, Utilisateur utilisateurModifie) {
        Utilisateur existant = getById(id);

        existant.setNom(utilisateurModifie.getNom());
        existant.setPrenom(utilisateurModifie.getPrenom());
        existant.setEmail(utilisateurModifie.getEmail());
        existant.setRole(utilisateurModifie.getRole());

        // Ne change le mot de passe que s'il est fourni
        if (utilisateurModifie.getMotDePasse() != null && !utilisateurModifie.getMotDePasse().isBlank()) {
            existant.setMotDePasse(utilisateurModifie.getMotDePasse());
        }

        return utilisateurRepository.save(existant);
    }

    @Override
    public void activerDesactiver(Long id, boolean actif) {
        Utilisateur utilisateur = getById(id);
        utilisateur.setActif(actif);
        utilisateurRepository.save(utilisateur);
    }

    @Override
    public Utilisateur getById(Long id) {
        return utilisateurRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé : " + id));
    }

    @Override
    public List<Utilisateur> getAll() {
        return utilisateurRepository.findAll();
    }

    @Override
    public Utilisateur getByEmail(String email) {
        return utilisateurRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé avec email : " + email));
    }
}