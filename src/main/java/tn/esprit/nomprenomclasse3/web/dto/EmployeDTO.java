package tn.esprit.nomprenomclasse3.web.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import tn.esprit.nomprenomclasse3.Domain.RoleEmploye;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmployeDTO {
    private Long idEmploye;
    private String nom;
    private String prenom;
    private RoleEmploye role;
    // Agence resumee (evite la boucle Agence -> employes -> agence)
    private Long idAgence;
    private String nomAgence;
}
