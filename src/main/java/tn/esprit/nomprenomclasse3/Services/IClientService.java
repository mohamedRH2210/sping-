package tn.esprit.nomprenomclasse3.Services;

import tn.esprit.nomprenomclasse3.Domain.Client;

import java.util.List;

public interface IClientService {
    Client addClient(Client client);
    Client getClient(Long id);
    List<Client> findAll();
}
