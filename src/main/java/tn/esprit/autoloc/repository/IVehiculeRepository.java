package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.data.jpa.repository.Query;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.Vehicule;

import java.math.BigDecimal;
import java.util.List;

public interface IVehiculeRepository extends JpaRepository<Vehicule, Long> {
    List<Vehicule> findByCategorie(CategorieVehicule categorie);
    List<Vehicule> findByCategorieAndTarifJournalierBetween(CategorieVehicule categorie, BigDecimal min , BigDecimal max);
    @Query("SELECT v FROM Vehicule v join v.reservations res join res.client c where c.email = :Email") //: deux point cad je peux utiliser un param

    List<Vehicule> afficherVehiculeReserves(String Email);
}
