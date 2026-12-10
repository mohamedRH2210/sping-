package tn.esprit.nomprenomclasse3.Domain;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import lombok.experimental.FieldDefaults;

import java.util.HashSet;
import java.util.Set;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Agence {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long idAgence;

    String nom;
    String ville;
    String adresse;
    String telephone;

    // Côté inverse (parent) : la clé étrangère est dans la table employe
    @OneToMany(mappedBy = "agence")
    @JsonManagedReference
    @ToString.Exclude
    @Builder.Default
    Set<Employe> employes = new HashSet<>();

    @OneToMany(mappedBy = "agence")
    @JsonIgnore
    @ToString.Exclude
    @Builder.Default
    Set<Vehicule> vehicules = new HashSet<>();

    /** Synchronise les deux côtés : agence.employes ET employe.agence */
    public void addEmploye(Employe employe) {
        employes.add(employe);
        employe.setAgence(this);
    }

    /** Désynchronise les deux côtés (l'employé n'est pas supprimé) */
    public void removeEmploye(Employe employe) {
        employes.remove(employe);
        employe.setAgence(null);
    }

    public void addVehicule(Vehicule vehicule) {
        vehicules.add(vehicule);
        vehicule.setAgence(this);
    }

    public void removeVehicule(Vehicule vehicule) {
        vehicules.remove(vehicule);
        vehicule.setAgence(null);
    }
}
