package com.gestion.parc.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "affectations")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Affectation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "materiel_id")
    private Materiel materiel;

    @ManyToOne
    @JoinColumn(name = "beneficiaire_id")
    private Utilisateur beneficiaire;

    @ManyToOne
    @JoinColumn(name = "service_id")
    private ServiceDepartement serviceDepartement;

    @ManyToOne
    @JoinColumn(name = "salle_id")
    private Salle salle;

    @ManyToOne
    @JoinColumn(name = "responsable_id")
    private Utilisateur responsable;

    private LocalDate dateAffectation;

    private LocalDate dateRestitution;

    @Enumerated(EnumType.STRING)
    private EtatMateriel etatRetour;

    private String observations;

    @Enumerated(EnumType.STRING)
    private StatutAffectation statut;
}