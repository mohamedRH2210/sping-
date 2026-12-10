package tn.esprit.nomprenomclasse3.Services;

import tn.esprit.nomprenomclasse3.Domain.Agence;

import java.util.List;

public interface IAgenceServices {
    Agence addAgence(Agence agence);
    Agence updateAgence(Agence agence);
    void deleteAgence(Long id);
    Agence getAgence(Long id);
    List<Agence> findAll();

    // Atelier 8 : affectation / désaffectation Agence - Employe
    Agence affecterEmploye(Long agenceId, Long employeId);
    Agence desaffecterEmploye(Long agenceId, Long employeId);
}
