package tn.esprit.nomprenomclasse3.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.nomprenomclasse3.Domain.Equipement;
import tn.esprit.nomprenomclasse3.Services.IEquipementService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("equipement")
@Tag(name = "Equipement")
public class EquipementRestController {
    private final IEquipementService equipementService;

    @PostMapping("add")
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Créer un(e) equipement")
    public Equipement add(@RequestBody Equipement equipement) {
        return equipementService.addEquipement(equipement);
    }

    @GetMapping
    @Operation(summary = "Lister")
    public List<Equipement> findAll() {
        return equipementService.findAll();
    }

    @GetMapping("get/{id}")
    @Operation(summary = "Lire par identifiant")
    public Equipement get(@PathVariable Long id) {
        return equipementService.getEquipement(id);
    }
}
