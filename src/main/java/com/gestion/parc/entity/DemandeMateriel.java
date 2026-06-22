package com.gestion.parc.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "demandes_materiel")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DemandeMateriel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "materiel_id")
    private Materiel materiel;

    @ManyToOne
    @JoinColumn(name = "demandeur_id")
    private Utilisateur demandeur;

    @ManyToOne
    @JoinColumn(name = "traite_par_id")
    private Utilisateur traitePar;

    private String motif;

    @Enumerated(EnumType.STRING)
    private StatutDemande statut;

    private LocalDateTime dateDemande = LocalDateTime.now();

    private LocalDateTime dateTraitement;

    private String commentaireRefus;
}