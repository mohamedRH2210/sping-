package tn.esprit.nomprenomclasse3.Services.Implimentations;

import org.junit.jupiter.api.Test;
import tn.esprit.nomprenomclasse3.Domain.Agence;
import tn.esprit.nomprenomclasse3.Domain.CategorieVehicule;
import tn.esprit.nomprenomclasse3.Domain.Equipement;
import tn.esprit.nomprenomclasse3.Domain.StatutVehicule;
import tn.esprit.nomprenomclasse3.Domain.Vehicule;
import tn.esprit.nomprenomclasse3.web.dto.VehiculeRequestDTO;
import tn.esprit.nomprenomclasse3.web.dto.VehiculeResponseDTO;
import tn.esprit.nomprenomclasse3.web.dto.VehiculeResumeDTO;
import tn.esprit.nomprenomclasse3.web.mapper.VehiculeMapper;
import tn.esprit.nomprenomclasse3.web.mapper.VehiculeMapperImpl;

import java.math.BigDecimal;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class VehiculeServicesTest {

    private final VehiculeMapper vehiculeMapper = new VehiculeMapperImpl();

    @Test
    void toDtoMapsAgencyNameAndEquipmentLabels() {
        Agence agence = new Agence();
        agence.setNom("Agence Tunis");

        Equipement equipement = new Equipement();
        equipement.setLibelle("GPS");

        Vehicule vehicule = new Vehicule();
        vehicule.setIdVehicule(7L);
        vehicule.setImmatriculation("123TU4567");
        vehicule.setMarque("Toyota");
        vehicule.setModele("Yaris");
        vehicule.setTarifJournalier(new BigDecimal("95.50"));
        vehicule.setAgence(agence);
        vehicule.setEquipements(Set.of(equipement));

        VehiculeResponseDTO dto = vehiculeMapper.toDto(vehicule);

        assertEquals(7L, dto.id());
        assertEquals("123TU4567", dto.immatriculation());
        assertEquals(new BigDecimal("95.50"), dto.tarifJournalier());
        assertEquals("Agence Tunis", dto.agenceNom());
        assertEquals(List.of("GPS"), dto.equipements());
    }

    @Test
    void toDtoAllowsVehicleWithoutAgency() {
        Vehicule vehicule = new Vehicule();
        vehicule.setModele("Yaris");

        VehiculeResponseDTO dto = vehiculeMapper.toDto(vehicule);

        assertEquals("Yaris", dto.modele());
        assertNull(dto.agenceNom());
    }

    @Test
    void toResumeDtoListKeepsOnlyEssentialFields() {
        Vehicule vehicule = new Vehicule();
        vehicule.setIdVehicule(3L);
        vehicule.setImmatriculation("123TU4567");
        vehicule.setMarque("Renault");
        vehicule.setModele("Clio");

        List<VehiculeResumeDTO> dtos = vehiculeMapper.toResumeDtoList(List.of(vehicule));

        assertEquals(1, dtos.size());
        assertEquals(new VehiculeResumeDTO(3L, "123TU4567", "Renault", "Clio"), dtos.get(0));
    }

    @Test
    void toEntityIgnoresIdAgencyAndSetsStatusDisponible() {
        VehiculeRequestDTO dto = new VehiculeRequestDTO("120TU1001", "Kia", "Picanto",
                CategorieVehicule.ECONOMIQUE, new BigDecimal("40"), 1L);

        Vehicule vehicule = vehiculeMapper.toEntity(dto);

        assertNull(vehicule.getIdVehicule());
        assertNull(vehicule.getAgence());
        assertEquals(StatutVehicule.DISPONIBLE, vehicule.getStatut());
        assertEquals("120TU1001", vehicule.getImmatriculation());
        assertTrue(vehicule.getEquipements().isEmpty());
    }
}