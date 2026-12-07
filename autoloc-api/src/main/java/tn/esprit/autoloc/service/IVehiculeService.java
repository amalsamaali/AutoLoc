package tn.esprit.autoloc.service;

import tn.esprit.autoloc.entity.StatutVehicule;
import tn.esprit.autoloc.entity.Vehicule;
import java.math.BigDecimal;
import java.util.List;

public interface IVehiculeService {
    Vehicule create(Vehicule entite);
    Vehicule findById(Long id);
    List<Vehicule> findAll();
    Vehicule update(Long id, Vehicule entite);
    void deleteById(Long id);
    Vehicule affecterVehicule(Long idVehicule, Long idAgence);
    Vehicule affecterEquipement(Long idVehicule, Long idEquipement);
    Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement);

    List<Vehicule> findByMarque(String marque);
    List<Vehicule> findByMarqueContaining(String chaine);
    List<Vehicule> findByTarifJournalierGreaterThan(BigDecimal tarif);
    List<Vehicule> findByMarqueAndStatut(String marque, StatutVehicule statut);
    List<Vehicule> findByStatutOrderByTarifJournalierAsc(StatutVehicule statut);

    List<Vehicule> getVehiculesByAgence(Long idAgence);

    List<Object[]> countVehiculesByAgence();
}
