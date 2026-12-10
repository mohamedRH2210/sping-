package tn.esprit.nomprenomclasse3.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.nomprenomclasse3.Domain.Client;
import tn.esprit.nomprenomclasse3.Services.IClientService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("client")
@Tag(name = "Client")
public class ClientRestController {
    private final IClientService clientService;

    @PostMapping("add")
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Créer un(e) client")
    public Client add(@RequestBody Client client) {
        return clientService.addClient(client);
    }

    @GetMapping
    @Operation(summary = "Lister")
    public List<Client> findAll() {
        return clientService.findAll();
    }

    @GetMapping("get/{id}")
    @Operation(summary = "Lire par identifiant")
    public Client get(@PathVariable Long id) {
        return clientService.getClient(id);
    }
}
