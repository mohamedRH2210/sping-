package tn.esprit.nomprenomclasse3.Services;

import tn.esprit.nomprenomclasse3.Domain.CategorieVehicule;
import tn.esprit.nomprenomclasse3.Domain.StatutVehicule;
import tn.esprit.nomprenomclasse3.web.dto.NbVehiculesAgenceDTO;
import tn.esprit.nomprenomclasse3.web.dto.VehiculeRequestDTO;
import tn.esprit.nomprenomclasse3.web.dto.VehiculeResponseDTO;
import tn.esprit.nomprenomclasse3.web.dto.VehiculeResumeDTO;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public interface IVehiculeServices {
    VehiculeResponseDTO findById(Long id);
    List<VehiculeResumeDTO> findAll();
    VehiculeResponseDTO create(VehiculeRequestDTO dto);
    VehiculeResponseDTO update(Long id, VehiculeRequestDTO dto);
    void deleteVehicule(Long id);

    VehiculeResponseDTO assignToAgence(Long idVehicule, Long idAgence);
    VehiculeResponseDTO unassigneToAgence(Long idVehicule);
    VehiculeResponseDTO affecterEquipement(Long vehiculeId, Long equipementId);
    VehiculeResponseDTO desaffecterEquipement(Long vehiculeId, Long equipementId);

    List<VehiculeResumeDTO> getVehiculesParCategorie(CategorieVehicule categorie);
    List<VehiculeResumeDTO> getVehiculesParCategorieEtTarif(CategorieVehicule categorie, BigDecimal min, BigDecimal max);
    List<VehiculeResumeDTO> getVehiculesReservesParClient(String email);

    List<VehiculeResumeDTO> findByMarque(String marque);
    List<VehiculeResumeDTO> findByCategorieEtStatut(CategorieVehicule categorie, StatutVehicule statut);
    List<VehiculeResumeDTO> findByTarifEntre(BigDecimal min, BigDecimal max);
    List<VehiculeResumeDTO> findByModeleContenant(String motCle);
    List<VehiculeResumeDTO> findByCategories(List<CategorieVehicule> categories);
    boolean existeImmatriculation(String immatriculation);
    long compterParStatut(StatutVehicule statut);
    List<VehiculeResumeDTO> findTroisMoinsChers();
    List<VehiculeResumeDTO> findByAgence(Long agenceId);
    List<VehiculeResumeDTO> findSansAgence();

    List<VehiculeResumeDTO> findByVilleAgence(String ville);
    List<VehiculeResumeDTO> findByEquipement(String libelle);
    List<VehiculeResumeDTO> findAvecAuMoinsNEquipements(long n);
    List<VehiculeResumeDTO> findReservesParClient(Long clientId);
    List<VehiculeResumeDTO> findJamaisReserves();
    List<VehiculeResumeDTO> findEnMaintenanceLe(LocalDate date);
    List<NbVehiculesAgenceDTO> compterParAgence();

    void Alert();
}