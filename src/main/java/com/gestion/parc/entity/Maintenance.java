package com.gestion.parc.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "maintenances")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Maintenance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "materiel_id")
    private Materiel materiel;

    @ManyToOne
    @JoinColumn(name = "declare_par_id")
    private Utilisateur declarePar;

    @ManyToOne
    @JoinColumn(name = "technicien_id")
    private Utilisateur technicien;

    private String descriptionPanne;

    private String diagnostic;

    private String solution;

    private LocalDate dateDeclaration;

    private LocalDate dateCloture;

    @Enumerated(EnumType.STRING)
    private EtatMateriel etatFinal;

    @Enumerated(EnumType.STRING)
    private StatutMaintenance statut;
}