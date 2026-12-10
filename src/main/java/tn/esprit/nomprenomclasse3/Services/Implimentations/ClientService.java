package tn.esprit.nomprenomclasse3.Services.Implimentations;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.nomprenomclasse3.Domain.Client;
import tn.esprit.nomprenomclasse3.Repository.IClientRepository;
import tn.esprit.nomprenomclasse3.Services.IClientService;
import tn.esprit.nomprenomclasse3.exception.ResourceNotFoundException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ClientService implements IClientService {
    private final IClientRepository clientRepository;

    @Override
    @Transactional
    public Client addClient(Client client) {
        return clientRepository.save(client);
    }

    @Override
    @Transactional(readOnly = true)
    public Client getClient(Long id) {
        return clientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Client", id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<Client> findAll() {
        return clientRepository.findAll();
    }
}
