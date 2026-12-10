package tn.esprit.autoloc.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record VehiculeRecord(

        @NotNull(message ="l'immatriculation est obligatoire")
        String immatriculation,
        @NotBlank(message = "la marque doit etre non vide")
        String marque,
        String modele,
        @Positive(message = "le tarif doit etre positive")
        BigDecimal tarif,
        String nomAgence

) {


}


