package tn.esprit.nomprenomclasse3.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.nomprenomclasse3.Domain.Employe;
import tn.esprit.nomprenomclasse3.Services.IEmployeService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("employe")
@Tag(name = "Employe")
public class EmployeRestController {
    private final IEmployeService employeService;

    @PostMapping("add")
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Créer un(e) employe")
    public Employe add(@RequestBody Employe employe) {
        return employeService.addEmploye(employe);
    }

    @GetMapping
    @Operation(summary = "Lister")
    public List<Employe> findAll() {
        return employeService.findAll();
    }

    @GetMapping("get/{id}")
    @Operation(summary = "Lire par identifiant")
    public Employe get(@PathVariable Long id) {
        return employeService.getEmploye(id);
    }
}
