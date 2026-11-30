package tn.esprit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.entity.StatutVehicule;
import tn.esprit.autoloc.entity.Vehicule;
import tn.esprit.autoloc.service.IVehiculeService;

import java.math.BigDecimal;
import java.util.List;

@Tag(name = "Vehicule - Recherches derivees")
@RestController
@RequestMapping("/api/vehicules")
@RequiredArgsConstructor
public class VehiculeRechercheController {
    private final IVehiculeService vehiculeService;

    @Operation(summary = "Partie I - Vehicules d'une marque precise",
            description = "findByMarque(String marque)")
    @GetMapping("/marque/{marque}")
    public ResponseEntity<List<Vehicule>> findByMarque(@PathVariable("marque") String marque) {
        return ResponseEntity.ok(vehiculeService.findByMarque(marque));
    }

    @Operation(summary = "Partie II - Vehicules dont la marque contient une chaine",
            description = "findByMarqueContaining(String chaine)")
    @GetMapping("/marque-contient")
    public ResponseEntity<List<Vehicule>> findByMarqueContaining(@RequestParam("q") String chaine) {
        return ResponseEntity.ok(vehiculeService.findByMarqueContaining(chaine));
    }

    @Operation(summary = "Partie III - Vehicules dont le tarif journalier est superieur a un montant",
            description = "findByTarifJournalierGreaterThan(BigDecimal tarif)")
    @GetMapping("/tarif-superieur/{tarif}")
    public ResponseEntity<List<Vehicule>> findByTarifJournalierGreaterThan(@PathVariable("tarif") BigDecimal tarif) {
        return ResponseEntity.ok(vehiculeService.findByTarifJournalierGreaterThan(tarif));
    }

    @Operation(summary = "Partie IV - Vehicules d'une marque avec un statut donne",
            description = "findByMarqueAndStatut(String marque, StatutVehicule statut)")
    @GetMapping("/marque/{marque}/statut/{statut}")
    public ResponseEntity<List<Vehicule>> findByMarqueAndStatut(
            @PathVariable("marque") String marque,
            @PathVariable("statut") StatutVehicule statut) {
        return ResponseEntity.ok(vehiculeService.findByMarqueAndStatut(marque, statut));
    }

    @Operation(summary = "Partie VI - Vehicules d'un statut tries par tarif journalier croissant",
            description = "findByStatutOrderByTarifJournalierAsc(StatutVehicule statut)")
    @GetMapping("/statut/{statut}/tri-tarif-croissant")
    public ResponseEntity<List<Vehicule>> findByStatutOrderByTarifJournalierAsc(
            @PathVariable("statut") StatutVehicule statut) {
        return ResponseEntity.ok(vehiculeService.findByStatutOrderByTarifJournalierAsc(statut));
    }
}
