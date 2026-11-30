package tn.esprit.autoloc.config;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import tn.esprit.autoloc.entity.Agence;
import tn.esprit.autoloc.entity.CategorieVehicule;
import tn.esprit.autoloc.entity.Client;
import tn.esprit.autoloc.entity.Maintenance;
import tn.esprit.autoloc.entity.Reservation;
import tn.esprit.autoloc.entity.StatutReservation;
import tn.esprit.autoloc.entity.StatutVehicule;
import tn.esprit.autoloc.entity.Vehicule;
import tn.esprit.autoloc.repository.IAgenceRepository;
import tn.esprit.autoloc.repository.IClientRepository;
import tn.esprit.autoloc.repository.IMaintenanceRepository;
import tn.esprit.autoloc.repository.IReservationRepository;
import tn.esprit.autoloc.repository.IVehiculeRepository;

@Slf4j
@Component
@RequiredArgsConstructor
public class DonneesDemoInitializer implements CommandLineRunner {

    private final IAgenceRepository agenceRepository;
    private final IVehiculeRepository vehiculeRepository;
    private final IClientRepository clientRepository;
    private final IReservationRepository reservationRepository;
    private final IMaintenanceRepository maintenanceRepository;

    @Override
    @Transactional
    public void run(String... args) {
        if (vehiculeRepository.count() >= 8 && reservationRepository.count() > 0) {
            return;
        }

        if (agenceRepository.count() < 3) {
            agenceRepository.saveAll(List.of(
                    agence("AutoLoc Tunis", "Tunis", "12 avenue Habib Bourguiba", "71234567"),
                    agence("AutoLoc Sousse", "Sousse", "5 rue de la Corniche", "73234567"),
                    agence("AutoLoc Sfax", "Sfax", "8 route de Gabes", "74234567")));
        }

        List<Agence> agences = agenceRepository.findAll();

        if (vehiculeRepository.count() < 8) {
            vehiculeRepository.saveAll(List.of(
                    vehicule("TN-DEMO-01", "Renault", "Clio", CategorieVehicule.CITADINE, 80, StatutVehicule.DISPONIBLE, agences.get(0)),
                    vehicule("TN-DEMO-02", "Renault", "Megane", CategorieVehicule.BERLINE, 120, StatutVehicule.DISPONIBLE, agences.get(1)),
                    vehicule("TN-DEMO-03", "Peugeot", "208", CategorieVehicule.CITADINE, 75, StatutVehicule.DISPONIBLE, agences.get(2)),
                    vehicule("TN-DEMO-04", "Peugeot", "3008", CategorieVehicule.SUV, 150, StatutVehicule.LOUE, agences.get(0)),
                    vehicule("TN-DEMO-05", "Toyota", "Corolla", CategorieVehicule.BERLINE, 110, StatutVehicule.DISPONIBLE, agences.get(1)),
                    vehicule("TN-DEMO-06", "Toyota", "RAV4", CategorieVehicule.SUV, 140, StatutVehicule.MAINTENANCE, agences.get(2)),
                    vehicule("TN-DEMO-07", "Kia", "Picanto", CategorieVehicule.CITADINE, 45, StatutVehicule.DISPONIBLE, agences.get(0)),
                    vehicule("TN-DEMO-08", "Hyundai", "Tucson", CategorieVehicule.SUV, 130, StatutVehicule.LOUE, agences.get(1)),
                    vehicule("TN-DEMO-09", "Dacia", "Duster", CategorieVehicule.SUV, 95, StatutVehicule.DISPONIBLE, agences.get(2))));
        }

        List<Vehicule> vehicules = vehiculeRepository.findAll();

        if (reservationRepository.count() == 0) {
            Client client = clientRepository.findAll().stream()
                    .findFirst()
                    .orElseGet(() -> clientRepository.save(client("Demo", "Client")));

            reservationRepository.saveAll(List.of(
                    reservation(vehicules.get(0), client, LocalDate.of(2025, 12, 10), LocalDate.of(2025, 12, 15), StatutReservation.TERMINEE),
                    reservation(vehicules.get(1), client, LocalDate.of(2026, 2, 1), LocalDate.of(2026, 2, 5), StatutReservation.CONFIRMEE),
                    reservation(vehicules.get(2), client, LocalDate.of(2026, 3, 10), LocalDate.of(2026, 3, 12), StatutReservation.CONFIRMEE),
                    reservation(vehicules.get(3), client, LocalDate.of(2026, 4, 1), LocalDate.of(2026, 4, 8), StatutReservation.EN_ATTENTE)));
        }

        if (maintenanceRepository.count() == 0) {
            maintenanceRepository.saveAll(List.of(
                    maintenance(vehicules.get(0), LocalDate.of(2025, 11, 1), LocalDate.of(2025, 11, 5), "Revision complete des freins"),
                    maintenance(vehicules.get(1), LocalDate.of(2026, 1, 10), LocalDate.of(2026, 1, 12), "Vidange et changement des filtres"),
                    maintenance(vehicules.get(2), LocalDate.of(2026, 2, 3), null, "Remplacement des pneus avant")));
        }

        log.info("Donnees de demonstration initialisees : {} agences, {} vehicules, {} reservations, {} maintenances",
                agenceRepository.count(), vehiculeRepository.count(),
                reservationRepository.count(), maintenanceRepository.count());
    }

    private Agence agence(String nom, String ville, String adresse, String telephone) {
        Agence a = new Agence();
        a.setNom(nom);
        a.setVille(ville);
        a.setAdresse(adresse);
        a.setTelephone(telephone);
        return a;
    }

    private Vehicule vehicule(String immatriculation, String marque, String modele,
                              CategorieVehicule categorie, double tarif, StatutVehicule statut, Agence agence) {
        Vehicule v = new Vehicule();
        v.setImmatriculation(immatriculation);
        v.setMarque(marque);
        v.setModele(modele);
        v.setCategorie(categorie);
        v.setTarifJournalier(BigDecimal.valueOf(tarif));
        v.setStatut(statut);
        v.setAgence(agence);
        return v;
    }

    private Client client(String nom, String prenom) {
        Client c = new Client();
        c.setNom(nom);
        c.setPrenom(prenom);
        c.setDateInscription(LocalDate.now());
        return c;
    }

    private Reservation reservation(Vehicule vehicule, Client client, LocalDate debut, LocalDate fin, StatutReservation statut) {
        Reservation r = new Reservation();
        r.setVehicule(vehicule);
        r.setClient(client);
        r.setDateDebut(debut);
        r.setDateFin(fin);
        r.setStatut(statut);
        return r;
    }

    private Maintenance maintenance(Vehicule vehicule, LocalDate debut, LocalDate fin, String description) {
        Maintenance m = new Maintenance();
        m.setVehicule(vehicule);
        m.setDateDebut(debut);
        m.setDateFin(fin);
        m.setDescription(description);
        return m;
    }
}
