package tn.esprit.nomprenomclasse3.Services.Implimentations;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.nomprenomclasse3.Domain.Equipement;
import tn.esprit.nomprenomclasse3.Repository.IEquipementRepository;
import tn.esprit.nomprenomclasse3.Services.IEquipementService;
import tn.esprit.nomprenomclasse3.exception.ResourceNotFoundException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EquipementService implements IEquipementService {
    private final IEquipementRepository equipementRepository;

    @Override
    @Transactional
    public Equipement addEquipement(Equipement equipement) {
        return equipementRepository.save(equipement);
    }

    @Override
    @Transactional(readOnly = true)
    public Equipement getEquipement(Long id) {
        return equipementRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Equipement", id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<Equipement> findAll() {
        return equipementRepository.findAll();
    }
}
