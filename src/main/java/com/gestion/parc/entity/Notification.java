package com.gestion.parc.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "notifications")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Notification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "destinataire_id")
    private Utilisateur destinataire;

    @ManyToOne
    @JoinColumn(name = "materiel_id")
    private Materiel materiel;

    private String message;

    @Enumerated(EnumType.STRING)
    private TypeNotification type;

    private boolean lue = false;

    private LocalDateTime dateCreation = LocalDateTime.now();
}