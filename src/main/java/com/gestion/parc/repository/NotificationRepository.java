package com.gestion.parc.repository;

import com.gestion.parc.entity.Notification;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NotificationRepository extends JpaRepository<Notification, Long> {

    List<Notification> findByDestinataireIdOrderByDateCreationDesc(Long destinataireId);

    List<Notification> findByDestinataireIdAndLueOrderByDateCreationDesc(Long destinataireId, boolean lue);

    long countByDestinataireIdAndLue(Long destinataireId, boolean lue);
}