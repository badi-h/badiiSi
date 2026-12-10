package tn.esprit.autoloc.mapper;

import org.mapstruct.Mapping;
import org.mapstruct.Mapper;
import tn.esprit.autoloc.DTO.VehiculeRecord;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.DTO.VehiculeDTO;

@Mapper(componentModel = "spring")
public interface VehiculeMapper {

    @Mapping(target = "immatriculation", source = "immatricule")
    @Mapping(target = "marque", source = "marque")
    @Mapping(target = "modele", source = "modele")
    @Mapping(target = "tarif", source = "tarifJournalier")
    @Mapping(target = "nomAgence", source = "agence.nom")
    VehiculeDTO toDto(Vehicule vehicule);
    @Mapping(target = "immatricule", ignore = true)
    @Mapping(target = "marque", ignore = true)
    @Mapping(target = "modele", ignore = true)
    @Mapping(target = "tarifJournalier", source = "tarif")
    @Mapping(target = "agence.nom", ignore = true)
    Vehicule toEntity(VehiculeDTO dto);

    @Mapping(source = "agence.nom", target = "nomAgence")
    @Mapping(source = "equipements", target = "equipements")
    VehiculeRecord toDto(Vehicule vehicule);

}