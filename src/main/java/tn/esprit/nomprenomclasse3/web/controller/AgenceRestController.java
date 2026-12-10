package tn.esprit.nomprenomclasse3.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.nomprenomclasse3.Domain.Agence;
import tn.esprit.nomprenomclasse3.Services.IAgenceServices;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("agence")
@Tag(name = "Agence")
public class AgenceRestController {
    private final IAgenceServices agenceServices;

    @PostMapping("add")
    public Agence createAgence(@RequestBody Agence agence) {
        return agenceServices.addAgence(agence);
    }

    @GetMapping
    public List<Agence> findAllAgences() {
        return agenceServices.findAll();
    }

    @GetMapping("get/{id}")
    public Agence getAgence(@PathVariable Long id) {
        return agenceServices.getAgence(id);
    }

    @PutMapping("update/{id}")
    public Agence updateAgence(@PathVariable Long id, @RequestBody Agence agence) {
        agence.setIdAgence(id);
        return agenceServices.updateAgence(agence);
    }

    @DeleteMapping("delete/{id}")
    public void deleteAgence(@PathVariable Long id) {
        agenceServices.deleteAgence(id);
    }

    // ---------- Atelier 8 : Agence - Employe ----------

    @PostMapping("{agenceId}/employes/{employeId}")
    @Operation(summary = "Affecter un employé à une agence")
    @ApiResponse(responseCode = "200", description = "Employé affecté")
    @ApiResponse(responseCode = "404", description = "Agence ou employé introuvable")
    @ApiResponse(responseCode = "409", description = "Employé déjà affecté")
    public Agence affecterEmploye(@PathVariable Long agenceId, @PathVariable Long employeId) {
        return agenceServices.affecterEmploye(agenceId, employeId);
    }

    @DeleteMapping("{agenceId}/employes/{employeId}")
    @Operation(summary = "Désaffecter un employé (il n'est pas supprimé)")
    @ApiResponse(responseCode = "200", description = "Employé désaffecté")
    @ApiResponse(responseCode = "404", description = "Agence ou employé introuvable")
    @ApiResponse(responseCode = "409", description = "Employé non affecté à cette agence")
    public Agence desaffecterEmploye(@PathVariable Long agenceId, @PathVariable Long employeId) {
        return agenceServices.desaffecterEmploye(agenceId, employeId);
    }
}
