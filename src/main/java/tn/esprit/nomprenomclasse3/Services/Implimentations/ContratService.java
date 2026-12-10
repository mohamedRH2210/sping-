package tn.esprit.nomprenomclasse3.Services.Implimentations;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.nomprenomclasse3.Domain.Contrat;
import tn.esprit.nomprenomclasse3.Domain.Paiement;
import tn.esprit.nomprenomclasse3.Domain.Reservation;
import tn.esprit.nomprenomclasse3.Repository.IContratRepository;
import tn.esprit.nomprenomclasse3.Repository.IReservationRepository;
import tn.esprit.nomprenomclasse3.Services.IContratService;
import tn.esprit.nomprenomclasse3.exception.BusinessRuleException;
import tn.esprit.nomprenomclasse3.exception.ResourceNotFoundException;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ContratService implements IContratService {
    private final IContratRepository contratRepository;
    private final IReservationRepository reservationRepository;

    @Override
    @Transactional
    public Contrat creerContrat(Long reservationId, Contrat contrat) {
        Reservation reservation = reservationRepository.findById(reservationId)
                .orElseThrow(() -> new ResourceNotFoundException("Reservation", reservationId));
        if (reservation.getContrat() != null) {
            throw new BusinessRuleException("La réservation " + reservationId
                    + " a déjà un contrat (" + reservation.getContrat().getIdContrat() + ")");
        }

        // On met de côté les paiements reçus en JSON pour les rattacher proprement
        List<Paiement> paiementsRecus = contrat.getPaiements() == null
                ? List.of() : new ArrayList<>(contrat.getPaiements());
        contrat.setPaiements(new HashSet<>());

        contrat.setReservation(reservation);
        contrat.setClient(reservation.getClient());
        reservation.setContrat(contrat);
        Contrat saved = contratRepository.save(contrat); // INSERT contrat

        // Si un paiement est invalide au milieu, toute la transaction est annulée (scénario 9)
        for (Paiement p : paiementsRecus) {
            verifierPaiement(p);
            saved.addPaiement(p);                         // INSERT paiement en cascade
        }
        return saved;
    }

    @Override
    @Transactional
    public Contrat ajouterPaiement(Long contratId, Paiement paiement) {
        Contrat contrat = findContrat(contratId);
        verifierPaiement(paiement);
        contrat.addPaiement(paiement);
        return contrat;
    }

    @Override
    @Transactional
    public Contrat retirerPaiement(Long contratId, Long paiementId) {
        Contrat contrat = findContrat(contratId);
        Paiement paiement = contrat.getPaiements().stream()
                .filter(p -> paiementId.equals(p.getIdPaiement()))
                .findFirst()
                .orElseThrow(() -> new BusinessRuleException("Le paiement " + paiementId
                        + " n'appartient pas au contrat " + contratId));
        contrat.removePaiement(paiement);   // orphanRemoval : DELETE paiement au commit
        return contrat;
    }

    @Override
    @Transactional
    public void supprimerContrat(Long contratId) {
        Contrat contrat = findContrat(contratId);
        if (contrat.getReservation() != null) {
            contrat.getReservation().setContrat(null);
        }
        contratRepository.delete(contrat);  // cascade : DELETE des paiements puis du contrat
    }

    @Override
    @Transactional(readOnly = true)
    public Contrat getContrat(Long contratId) {
        return findContrat(contratId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Contrat> findAll() {
        return contratRepository.findAll();
    }

    private Contrat findContrat(Long id) {
        return contratRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Contrat", id));
    }

    private void verifierPaiement(Paiement paiement) {
        if (paiement.getMontant() == null || paiement.getMontant().compareTo(BigDecimal.ZERO) <= 0) {
            throw new BusinessRuleException("Montant de paiement invalide : " + paiement.getMontant());
        }
    }
}
