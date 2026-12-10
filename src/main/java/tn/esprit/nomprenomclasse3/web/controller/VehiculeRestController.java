package tn.esprit.nomprenomclasse3.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.nomprenomclasse3.Domain.CategorieVehicule;
import tn.esprit.nomprenomclasse3.Domain.StatutVehicule;
import tn.esprit.nomprenomclasse3.Services.IVehiculeServices;
import tn.esprit.nomprenomclasse3.web.dto.NbVehiculesAgenceDTO;
import tn.esprit.nomprenomclasse3.web.dto.VehiculeRequestDTO;
import tn.esprit.nomprenomclasse3.web.dto.VehiculeResponseDTO;
import tn.esprit.nomprenomclasse3.web.dto.VehiculeResumeDTO;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("vehicules")
@Tag(name = "Vehicule")
public class VehiculeRestController {

    private final IVehiculeServices iVehiculeServices;

    @GetMapping
    @Operation(summary = "Lister les vehicules (format resume)")
    public List<VehiculeResumeDTO> findAll() {
        return iVehiculeServices.findAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Consulter un vehicule (nom de l'agence et libelles des equipements)")
    public VehiculeResponseDTO findById(@PathVariable Long id) {
        return iVehiculeServices.findById(id);
    }

    @PostMapping
    @Operation(summary = "Creer un vehicule")
    public ResponseEntity<VehiculeResponseDTO> create(@Valid @RequestBody VehiculeRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(iVehiculeServices.create(dto));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Modifier un vehicule")
    public VehiculeResponseDTO update(@PathVariable Long id, @Valid @RequestBody VehiculeRequestDTO dto) {
        return iVehiculeServices.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer un vehicule")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        iVehiculeServices.deleteVehicule(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{idVehicule}/agence/{idAgence}")
    @Operation(summary = "Affecter un vehicule a une agence")
    public VehiculeResponseDTO assignToAgence(@PathVariable Long idVehicule, @PathVariable Long idAgence) {
        return iVehiculeServices.assignToAgence(idVehicule, idAgence);
    }

    @DeleteMapping("/{idVehicule}/agence")
    @Operation(summary = "Desaffecter un vehicule de son agence")
    public VehiculeResponseDTO unassigneToAgence(@PathVariable Long idVehicule) {
        return iVehiculeServices.unassigneToAgence(idVehicule);
    }

    @PostMapping("/{idVehicule}/equipements/{idEquipement}")
    @Operation(summary = "Affecter un equipement a un vehicule")
    public VehiculeResponseDTO affecterEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return iVehiculeServices.affecterEquipement(idVehicule, idEquipement);
    }

    @DeleteMapping("/{idVehicule}/equipements/{idEquipement}")
    @Operation(summary = "Retirer un equipement d'un vehicule")
    public VehiculeResponseDTO desaffecterEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return iVehiculeServices.desaffecterEquipement(idVehicule, idEquipement);
    }

    @GetMapping("/categorie/{categorie}")
    @Operation(summary = "Lister les vehicules d'une categorie")
    public List<VehiculeResumeDTO> findByCategorie(@PathVariable CategorieVehicule categorie) {
        return iVehiculeServices.getVehiculesParCategorie(categorie);
    }

    @GetMapping("/categorie/{categorie}/tarif/{min}/{max}")
    @Operation(summary = "Lister les vehicules d'une categorie dont le tarif est entre min et max")
    public List<VehiculeResumeDTO> findByCategorieEtTarif(@PathVariable CategorieVehicule categorie,
                                                          @PathVariable BigDecimal min,
                                                          @PathVariable BigDecimal max) {
        return iVehiculeServices.getVehiculesParCategorieEtTarif(categorie, min, max);
    }

    @GetMapping("/client")
    @Operation(summary = "Lister les vehicules reserves par un client (email)")
    public List<VehiculeResumeDTO> getVehiculesReservesParClient(@RequestParam String email) {
        return iVehiculeServices.getVehiculesReservesParClient(email);
    }

    @GetMapping("/recherche/marque/{marque}")
    @Operation(summary = "K1 - Vehicules d'une marque")
    public List<VehiculeResumeDTO> findByMarque(@PathVariable String marque) {
        return iVehiculeServices.findByMarque(marque);
    }

    @GetMapping("/recherche/categorie/{categorie}/statut/{statut}")
    @Operation(summary = "K2 - Vehicules d'une categorie et d'un statut")
    public List<VehiculeResumeDTO> findByCategorieEtStatut(@PathVariable CategorieVehicule categorie,
                                                           @PathVariable StatutVehicule statut) {
        return iVehiculeServices.findByCategorieEtStatut(categorie, statut);
    }

    @GetMapping("/recherche/tarif/{min}/{max}")
    @Operation(summary = "K3 - Tarif entre min et max, tries par tarif croissant")
    public List<VehiculeResumeDTO> findByTarifEntre(@PathVariable BigDecimal min, @PathVariable BigDecimal max) {
        return iVehiculeServices.findByTarifEntre(min, max);
    }

    @GetMapping("/recherche/modele/{motCle}")
    @Operation(summary = "K4 - Modele contenant un mot-cle (sans tenir compte de la casse)")
    public List<VehiculeResumeDTO> findByModeleContenant(@PathVariable String motCle) {
        return iVehiculeServices.findByModeleContenant(motCle);
    }

    @GetMapping("/recherche/categories/{categories}")
    @Operation(summary = "K5 - Vehicules appartenant a une liste de categories (ex. SUV,LUXE)")
    public List<VehiculeResumeDTO> findByCategories(@PathVariable List<CategorieVehicule> categories) {
        return iVehiculeServices.findByCategories(categories);
    }

    @GetMapping("/recherche/immatriculation/{immatriculation}/existe")
    @Operation(summary = "K6 - Une immatriculation existe-t-elle deja ?")
    public boolean existeImmatriculation(@PathVariable String immatriculation) {
        return iVehiculeServices.existeImmatriculation(immatriculation);
    }

    @GetMapping("/recherche/statut/{statut}/nombre")
    @Operation(summary = "K7 - Nombre de vehicules dans un statut")
    public long compterParStatut(@PathVariable StatutVehicule statut) {
        return iVehiculeServices.compterParStatut(statut);
    }

    @GetMapping("/recherche/moins-chers")
    @Operation(summary = "K8 - Les 3 vehicules les moins chers")
    public List<VehiculeResumeDTO> findTroisMoinsChers() {
        return iVehiculeServices.findTroisMoinsChers();
    }

    @GetMapping("/recherche/agence/{agenceId}")
    @Operation(summary = "K9 - Vehicules d'une agence")
    public List<VehiculeResumeDTO> findByAgence(@PathVariable Long agenceId) {
        return iVehiculeServices.findByAgence(agenceId);
    }

    @GetMapping("/recherche/sans-agence")
    @Operation(summary = "K10 - Vehicules sans agence")
    public List<VehiculeResumeDTO> findSansAgence() {
        return iVehiculeServices.findSansAgence();
    }

    @GetMapping("/ville/{ville}")
    @Operation(summary = "J1 - Vehicules des agences d'une ville")
    public List<VehiculeResumeDTO> findByVilleAgence(@PathVariable String ville) {
        return iVehiculeServices.findByVilleAgence(ville);
    }

    @GetMapping("/equipement/{libelle}")
    @Operation(summary = "J2 - Vehicules possedant un equipement donne")
    public List<VehiculeResumeDTO> findByEquipement(@PathVariable String libelle) {
        return iVehiculeServices.findByEquipement(libelle);
    }

    @GetMapping("/equipements/au-moins/{n}")
    @Operation(summary = "J3 - Vehicules possedant au moins N equipements")
    public List<VehiculeResumeDTO> findAvecAuMoinsNEquipements(@PathVariable long n) {
        return iVehiculeServices.findAvecAuMoinsNEquipements(n);
    }

    @GetMapping("/reserves/client/{clientId}")
    @Operation(summary = "J4 - Vehicules deja reserves par un client")
    public List<VehiculeResumeDTO> findReservesParClient(@PathVariable Long clientId) {
        return iVehiculeServices.findReservesParClient(clientId);
    }

    @GetMapping("/jamais-reserves")
    @Operation(summary = "J5 - Vehicules jamais reserves")
    public List<VehiculeResumeDTO> findJamaisReserves() {
        return iVehiculeServices.findJamaisReserves();
    }

    @GetMapping("/maintenance/{date}")
    @Operation(summary = "J6 - Vehicules en maintenance a une date (AAAA-MM-JJ)")
    public List<VehiculeResumeDTO> findEnMaintenanceLe(
            @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return iVehiculeServices.findEnMaintenanceLe(date);
    }

    @GetMapping("/nombre-par-agence")
    @Operation(summary = "J8 - Nombre de vehicules par agence")
    public List<NbVehiculesAgenceDTO> compterParAgence() {
        return iVehiculeServices.compterParAgence();
    }
}