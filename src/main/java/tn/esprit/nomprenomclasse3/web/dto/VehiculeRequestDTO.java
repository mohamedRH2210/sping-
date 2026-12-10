package tn.esprit.nomprenomclasse3.web.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import tn.esprit.nomprenomclasse3.Domain.CategorieVehicule;

import java.math.BigDecimal;

public record VehiculeRequestDTO(
        @NotBlank(message = "L'immatriculation est obligatoire")
        @Pattern(regexp = "^(\\d{1,3}TU\\d{1,4})?$",
                message = "L'immatriculation doit respecter le format 120TU1001")
        String immatriculation,

        @NotBlank(message = "La marque est obligatoire")
        @Size(max = 30, message = "La marque ne doit pas depasser 30 caracteres")
        String marque,

        @NotBlank(message = "Le modele est obligatoire")
        @Size(max = 30, message = "Le modele ne doit pas depasser 30 caracteres")
        String modele,

        @NotNull(message = "La categorie est obligatoire")
        CategorieVehicule categorie,

        @NotNull(message = "Le tarif journalier est obligatoire")
        @Positive(message = "Le tarif journalier doit etre strictement positif")
        BigDecimal tarifJournalier,

        @NotNull(message = "L'agence est obligatoire")
        Long agenceId
) { }