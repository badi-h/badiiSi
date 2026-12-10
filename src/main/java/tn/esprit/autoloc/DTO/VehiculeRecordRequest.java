package tn.esprit.autoloc.DTO;
import jakarta.validation.constraints.*;
import tn.esprit.autoloc.domain.CategorieVehicule;
import java.math.BigDecimal;
public record VehiculeRecordRequest(

        @NotBlank(message = "l'immatriculation est obligatoire")
        @Pattern(regexp = "^\\d{1,3}TU\\d{1,4}$", message = "Format attendu : ex. 120TU1001")

        String immatriculation,

        @NotBlank(message = "la marque doit etre non vide")
        @Size(max = 30, message="il faut pas depaser 30 caractére")
        String marque,

        @NotBlank(message = "le modele est obligatoire")
        @Size(max = 30, message="il faut pas depaser 30 caractére")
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
