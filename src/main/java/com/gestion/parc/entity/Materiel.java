package com.gestion.parc.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "materiels")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Materiel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String codeInventaire;

    @ManyToOne
    @JoinColumn(name = "categorie_id")
    private Categorie categorie;

    private String marque;
    private String modele;

    @Column(unique = true)
    private String numeroSerie;

    private LocalDate dateAchat;

    @ManyToOne
    @JoinColumn(name = "fournisseur_id")
    private Fournisseur fournisseur;

    private LocalDate dateFinGarantie;

    @Enumerated(EnumType.STRING)
    private EtatMateriel etat;

    @Enumerated(EnumType.STRING)
    private StatutMateriel statut;

    @ManyToOne
    @JoinColumn(name = "salle_id")
    private Salle salle;

    private String commentaire;
}