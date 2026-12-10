package tn.esprit.nomprenomclasse3.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.nomprenomclasse3.Domain.Contrat;
import tn.esprit.nomprenomclasse3.Domain.Paiement;
import tn.esprit.nomprenomclasse3.Services.IContratService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@Tag(name = "Contrat & Paiements")
public class ContratRestController {
    private final IContratService contratService;

    @PostMapping("reservations/{reservationId}/contrat")
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Créer le contrat d'une réservation, avec ses paiements, en un seul appel")
    @ApiResponse(responseCode = "201", description = "Contrat et paiements créés")
    @ApiResponse(responseCode = "404", description = "Réservation introuvable")
    @ApiResponse(responseCode = "409", description = "La réservation a déjà un contrat, ou paiement invalide (rollback)")
    public Contrat creerContrat(@PathVariable Long reservationId, @RequestBody Contrat contrat) {
        return contratService.creerContrat(reservationId, contrat);
    }

    @GetMapping("contrats")
    @Operation(summary = "Lister les contrats")
    public List<Contrat> findAll() {
        return contratService.findAll();
    }

    @GetMapping("contrats/{id}")
    @Operation(summary = "Lire un contrat et ses paiements")
    @ApiResponse(responseCode = "404", description = "Contrat introuvable")
    public Contrat getContrat(@PathVariable Long id) {
        return contratService.getContrat(id);
    }

    @PostMapping("contrats/{id}/paiements")
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Ajouter un paiement au contrat")
    @ApiResponse(responseCode = "201", description = "Paiement ajouté")
    @ApiResponse(responseCode = "404", description = "Contrat introuvable")
    @ApiResponse(responseCode = "409", description = "Montant invalide")
    public Contrat ajouterPaiement(@PathVariable Long id, @RequestBody Paiement paiement) {
        return contratService.ajouterPaiement(id, paiement);
    }

    @DeleteMapping("contrats/{id}/paiements/{paiementId}")
    @Operation(summary = "Retirer (supprimer) un paiement du contrat — orphanRemoval")
    @ApiResponse(responseCode = "200", description = "Paiement supprimé")
    @ApiResponse(responseCode = "404", description = "Contrat introuvable")
    @ApiResponse(responseCode = "409", description = "Le paiement n'appartient pas à ce contrat")
    public Contrat retirerPaiement(@PathVariable Long id, @PathVariable Long paiementId) {
        return contratService.retirerPaiement(id, paiementId);
    }

    @DeleteMapping("contrats/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Supprimer un contrat et, en cascade, ses paiements")
    @ApiResponse(responseCode = "204", description = "Contrat et paiements supprimés")
    @ApiResponse(responseCode = "404", description = "Contrat introuvable")
    public void supprimerContrat(@PathVariable Long id) {
        contratService.supprimerContrat(id);
    }
}
