package tn.esprit.nomprenomclasse3.Services.Implimentations;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.nomprenomclasse3.Domain.Employe;
import tn.esprit.nomprenomclasse3.Repository.IEmployeRepository;
import tn.esprit.nomprenomclasse3.Services.IEmployeService;
import tn.esprit.nomprenomclasse3.exception.ResourceNotFoundException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeService implements IEmployeService {
    private final IEmployeRepository employeRepository;

    @Override
    @Transactional
    public Employe addEmploye(Employe employe) {
        return employeRepository.save(employe);
    }

    @Override
    @Transactional(readOnly = true)
    public Employe getEmploye(Long id) {
        return employeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employe", id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<Employe> findAll() {
        return employeRepository.findAll();
    }
}
