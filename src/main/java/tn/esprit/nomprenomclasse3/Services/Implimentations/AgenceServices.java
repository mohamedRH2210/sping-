package tn.esprit.nomprenomclasse3.Services.Implimentations;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.nomprenomclasse3.Domain.Agence;
import tn.esprit.nomprenomclasse3.Domain.Employe;
import tn.esprit.nomprenomclasse3.Repository.IAgenceRepository;
import tn.esprit.nomprenomclasse3.Repository.IEmployeRepository;
import tn.esprit.nomprenomclasse3.Services.IAgenceServices;
import tn.esprit.nomprenomclasse3.exception.BusinessRuleException;
import tn.esprit.nomprenomclasse3.exception.ResourceNotFoundException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AgenceServices implements IAgenceServices {
    private final IAgenceRepository agenceRepository;
    private final IEmployeRepository employeRepository;

    @Override
    @Transactional
    public Agence addAgence(Agence agence) {
        return agenceRepository.save(agence);
    }

    @Override
    @Transactional
    public Agence updateAgence(Agence agence) {
        return agenceRepository.save(agence);
    }

    @Override
    @Transactional
    public void deleteAgence(Long id) {
        agenceRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public Agence getAgence(Long id) {
        return findAgence(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Agence> findAll() {
        return agenceRepository.findAll();
    }

    @Override
    @Transactional
    public Agence affecterEmploye(Long agenceId, Long employeId) {
        Agence agence = findAgence(agenceId);
        Employe employe = findEmploye(employeId);
        if (employe.getAgence() != null) {
            throw new BusinessRuleException("L'employé " + employeId
                    + " est déjà affecté à l'agence " + employe.getAgence().getIdAgence());
        }
        agence.addEmploye(employe);   // dirty checking : UPDATE employe au commit
        return agence;
    }

    @Override
    @Transactional
    public Agence desaffecterEmploye(Long agenceId, Long employeId) {
        Agence agence = findAgence(agenceId);
        Employe employe = findEmploye(employeId);
        if (employe.getAgence() == null || !agence.getIdAgence().equals(employe.getAgence().getIdAgence())) {
            throw new BusinessRuleException("L'employé " + employeId
                    + " n'est pas affecté à l'agence " + agenceId);
        }
        agence.removeEmploye(employe); // l'employé reste en base, sans agence
        return agence;
    }

    private Agence findAgence(Long id) {
        return agenceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Agence", id));
    }

    private Employe findEmploye(Long id) {
        return employeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employe", id));
    }
}
