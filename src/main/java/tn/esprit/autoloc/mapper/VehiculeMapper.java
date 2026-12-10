package tn.esprit.autoloc.mapper;

import org.mapstruct.Mapping;
import org.mapstruct.Mapper;
import tn.esprit.autoloc.DTO.VehiculeRecord;
import tn.esprit.autoloc.DTO.VehiculeRecordRequest;
import tn.esprit.autoloc.DTO.VehiculeRecordResume;
import tn.esprit.autoloc.domain.Equipement;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.DTO.VehiculeDTO;

import java.util.List;

@Mapper(componentModel = "spring")
public interface VehiculeMapper {

    @Mapping(target = "immatriculation", source = "immatricule")
    @Mapping(target = "marque", source = "marque")
    @Mapping(target = "modele", source = "modele")
    @Mapping(target = "tarif", source = "tarifJournalier")
    @Mapping(target = "nomAgence", source = "agence.nom")

    @Mapping(target = "equipements", source = "equipements")

    VehiculeDTO toDto(Vehicule vehicule);

    @Mapping(target = "immatricule", ignore = true)
    @Mapping(target = "marque", ignore = true)
    @Mapping(target = "modele", ignore = true)
    @Mapping(target = "tarifJournalier", source = "tarif")
    @Mapping(target = "agence.nom", ignore = true)
    @Mapping(target = "equipements", ignore = true)
    Vehicule toEntity(VehiculeDTO dto);

    // 1. Entité -> DTO détaillé
    @Mapping(target = "immatriculation", source = "immatricule")
    @Mapping(target = "tarif", source = "tarifJournalier")
    @Mapping(target = "nomAgence", source = "agence.nom")
    VehiculeRecord toRecordDto(Vehicule vehicule);

    // 2. Entité -> DTO résumé
    VehiculeRecordResume toResumeDto(Vehicule vehicule);
    List<VehiculeRecordResume> toResumeDtoList(List<Vehicule> vehicules);

    // 3. DTO -> Entité
    @Mapping(target = "idVehicule", ignore = true)
    @Mapping(target = "statut", constant = "DISPONIBLE")
    @Mapping(target = "agence", ignore = true)
    @Mapping(target = "equipements", ignore = true)
    @Mapping(target = "reservations", ignore = true)
    Vehicule toEntity(VehiculeRecordRequest dto);

    // 4. Conversion d'un élément de la collection d'équipements
    default String toLibelle(Equipement equipement) {
        return equipement != null ? equipement.getLibelle() : null;
}
}