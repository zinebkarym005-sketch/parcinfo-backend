package com.gestion.parc.service;

import com.gestion.parc.entity.Notification;
import com.gestion.parc.entity.TypeNotification;

import java.util.List;

public interface NotificationService {

    // Méthode utilitaire appelée depuis les autres services (Maintenance, Affectation)
    void creer(Long destinataireId, Long materielId, TypeNotification type, String message);

    List<Notification> getByUtilisateur(Long utilisateurId);

    List<Notification> getNonLues(Long utilisateurId);

    long countNonLues(Long utilisateurId);

    void marquerCommeLue(Long notificationId);

    void marquerToutesCommeLues(Long utilisateurId);
}