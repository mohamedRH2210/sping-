package tn.esprit.nomprenomclasse3.Services;

import tn.esprit.nomprenomclasse3.Domain.Contrat;
import tn.esprit.nomprenomclasse3.Domain.Paiement;

import java.util.List;

public interface IContratService {
    // Reservation - Contrat (OneToOne) + Contrat - Paiement (composition)
    Contrat creerContrat(Long reservationId, Contrat contrat);
    Contrat ajouterPaiement(Long contratId, Paiement paiement);
    Contrat retirerPaiement(Long contratId, Long paiementId);
    void supprimerContrat(Long contratId);
    Contrat getContrat(Long contratId);
    List<Contrat> findAll();
}
