package com.gestion.parc.service.impl;

import com.gestion.parc.entity.Materiel;
import com.gestion.parc.entity.Notification;
import com.gestion.parc.entity.TypeNotification;
import com.gestion.parc.entity.Utilisateur;
import com.gestion.parc.repository.MaterielRepository;
import com.gestion.parc.repository.NotificationRepository;
import com.gestion.parc.repository.UtilisateurRepository;
import com.gestion.parc.service.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NotificationServiceImpl implements NotificationService {

    @Autowired
    private NotificationRepository notificationRepository;

    @Autowired
    private UtilisateurRepository utilisateurRepository;

    @Autowired
    private MaterielRepository materielRepository;

    @Override
    public void creer(Long destinataireId, Long materielId, TypeNotification type, String message) {
        if (destinataireId == null) {
            return;
        }

        Utilisateur destinataire = utilisateurRepository.findById(destinataireId).orElse(null);
        if (destinataire == null) {
            return;
        }

        Notification notification = new Notification();
        notification.setDestinataire(destinataire);
        notification.setType(type);
        notification.setMessage(message);
        notification.setLue(false);

        if (materielId != null) {
            Materiel materiel = materielRepository.findById(materielId).orElse(null);
            notification.setMateriel(materiel);
        }

        notificationRepository.save(notification);
    }

    @Override
    public List<Notification> getByUtilisateur(Long utilisateurId) {
        return notificationRepository.findByDestinataireIdOrderByDateCreationDesc(utilisateurId);
    }

    @Override
    public List<Notification> getNonLues(Long utilisateurId) {
        return notificationRepository.findByDestinataireIdAndLueOrderByDateCreationDesc(utilisateurId, false);
    }

    @Override
    public long countNonLues(Long utilisateurId) {
        return notificationRepository.countByDestinataireIdAndLue(utilisateurId, false);
    }

    @Override
    public void marquerCommeLue(Long notificationId) {
        Notification notification = notificationRepository.findById(notificationId)
                .orElseThrow(() -> new RuntimeException("Notification non trouvee"));
        notification.setLue(true);
        notificationRepository.save(notification);
    }

    @Override
    public void marquerToutesCommeLues(Long utilisateurId) {
        List<Notification> nonLues = getNonLues(utilisateurId);
        for (Notification n : nonLues) {
            n.setLue(true);
        }
        notificationRepository.saveAll(nonLues);
    }
}