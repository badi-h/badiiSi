package tn.esprit.autoloc.DTO;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import tn.esprit.autoloc.domain.CategorieVehicule;
import java.math.BigDecimal;
public record VehiculeRecordRequest(

        @NotBlank(message = "l'immatriculation est obligatoire")
        String immatriculation,

        @NotBlank(message = "la marque doit etre non vide")
        String marque,

        @NotBlank(message = "le modele est obligatoire")
        String modele,

        @NotNull(message = "la categorie est obligatoire")
        CategorieVehicule categorie,

        @NotNull(message = "le tarif est obligatoire")
        @Positive(message = "le tarif doit etre positif")
        BigDecimal tarifJournalier,

        @NotNull(message = "l'identifiant de l'agence est obligatoire")
        Long idAgence
) {


}
