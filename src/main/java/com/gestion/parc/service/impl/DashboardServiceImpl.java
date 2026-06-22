package com.gestion.parc.service.impl;

import com.gestion.parc.entity.StatutMateriel;
import com.gestion.parc.entity.StatutMaintenance;
import com.gestion.parc.repository.CategorieRepository;
import com.gestion.parc.repository.MaintenanceRepository;
import com.gestion.parc.repository.MaterielRepository;
import com.gestion.parc.entity.Categorie;
import com.gestion.parc.entity.Materiel;
import com.gestion.parc.service.DashboardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class DashboardServiceImpl implements DashboardService {

    @Autowired
    private MaterielRepository materielRepository;

    @Autowired
    private MaintenanceRepository maintenanceRepository;

    @Autowired
    private CategorieRepository categorieRepository;

    @Override
    public Map<String, Object> getStatistiques() {
        Map<String, Object> stats = new HashMap<>();

        List<Materiel> tousLesMateriels = materielRepository.findAll();

        // Total des équipements
        stats.put("totalMateriels", tousLesMateriels.size());

        // Répartition par statut
        long disponibles = materielRepository.findByStatut(StatutMateriel.DISPONIBLE).size();
        long affectes = materielRepository.findByStatut(StatutMateriel.AFFECTE).size();
        long enMaintenance = materielRepository.findByStatut(StatutMateriel.EN_MAINTENANCE).size();
        long horsService = materielRepository.findByStatut(StatutMateriel.HORS_SERVICE).size();

        stats.put("materielsDisponibles", disponibles);
        stats.put("materielsAffectes", affectes);
        stats.put("materielsEnMaintenance", enMaintenance);
        stats.put("materielsHorsService", horsService);

        // Pannes
        long pannesDeclarees = maintenanceRepository.findByStatut(StatutMaintenance.DECLAREE).size();
        long pannesEnCours = maintenanceRepository.findByStatut(StatutMaintenance.EN_COURS).size();
        long pannesCloturees = maintenanceRepository.findByStatut(StatutMaintenance.CLOTUREE).size();

        stats.put("pannesDeclarees", pannesDeclarees);
        stats.put("pannesEnCours", pannesEnCours);
        stats.put("pannesCloturees", pannesCloturees);

        // Répartition par catégorie
        Map<String, Long> parCategorie = tousLesMateriels.stream()
                .filter(m -> m.getCategorie() != null)
                .collect(Collectors.groupingBy(
                        m -> m.getCategorie().getNom(),
                        Collectors.counting()
                ));
        stats.put("repartitionParCategorie", parCategorie);

        return stats;
    }
}