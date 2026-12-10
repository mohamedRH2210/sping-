package tn.esprit.nomprenomclasse3.Services;

import tn.esprit.nomprenomclasse3.Domain.Employe;

import java.util.List;

public interface IEmployeService {
    Employe addEmploye(Employe employe);
    Employe getEmploye(Long id);
    List<Employe> findAll();
}
