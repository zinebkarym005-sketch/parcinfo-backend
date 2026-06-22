package com.gestion.parc.service.impl;

import com.gestion.parc.entity.Affectation;
import com.gestion.parc.entity.Avis;
import com.gestion.parc.entity.StatutAffectation;
import com.gestion.parc.repository.AffectationRepository;
import com.gestion.parc.repository.AvisRepository;
import com.gestion.parc.service.AvisService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class AvisServiceImpl implements AvisService {

    @Autowired
    private AvisRepository avisRepository;

    @Autowired
    private AffectationRepository affectationRepository;

    @Override
    public Avis creer(Long affectationId, int note, String commentaire, String emailConnecte) {
        Affectation affectation = affectationRepository.findById(affectationId)
                .orElseThrow(() -> new RuntimeException("Affectation non trouvee"));

        // Verifie que c'est bien le beneficiaire concerne qui note
        if (!affectation.getBeneficiaire().getEmail().equals(emailConnecte)) {
            throw new RuntimeException("Vous ne pouvez noter que vos propres affectations");
        }

        if (affectation.getStatut() != StatutAffectation.CLOTUREE) {
            throw new RuntimeException("Vous ne pouvez noter qu'apres restitution du materiel");
        }

        if (avisRepository.findByAffectationId(affectationId).isPresent()) {
            throw new RuntimeException("Cette affectation a deja ete notee");
        }

        if (note < 1 || note > 5) {
            throw new RuntimeException("La note doit etre comprise entre 1 et 5");
        }

        Avis avis = new Avis();
        avis.setAffectation(affectation);
        avis.setMateriel(affectation.getMateriel());
        avis.setBeneficiaire(affectation.getBeneficiaire());
        avis.setNote(note);
        avis.setCommentaire(commentaire);

        return avisRepository.save(avis);
    }

    @Override
    public List<Avis> getByMateriel(Long materielId) {
        return avisRepository.findByMaterielId(materielId);
    }

    @Override
    public List<Avis> getAll() {
        return avisRepository.findAll();
    }

    @Override
    public Map<String, Object> getMoyenneParMateriel(Long materielId) {
        List<Avis> avisList = avisRepository.findByMaterielId(materielId);

        Map<String, Object> resultat = new HashMap<>();

        if (avisList.isEmpty()) {
            resultat.put("moyenne", 0.0);
            resultat.put("nombreAvis", 0);
            return resultat;
        }

        double moyenne = avisList.stream()
                .mapToInt(Avis::getNote)
                .average()
                .orElse(0.0);

        resultat.put("moyenne", Math.round(moyenne * 10) / 10.0);
        resultat.put("nombreAvis", avisList.size());

        return resultat;
    }
}