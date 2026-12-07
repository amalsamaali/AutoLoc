package tn.esprit.autoloc.repository;

import java.time.LocalDate;
import java.util.List;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import tn.esprit.autoloc.entity.Reservation;

public interface IReservationRepository extends JpaRepository<Reservation, Long> {

    @Override
    @EntityGraph(attributePaths = {"client", "vehicule"})
    List<Reservation> findAll();

    @EntityGraph(attributePaths = {"client", "vehicule"})
    List<Reservation> findByClient_IdClient(Long idClient);

    @EntityGraph(attributePaths = {"client", "vehicule"})
    List<Reservation> findByDateDebutAfter(LocalDate date);

    @Query("SELECT r.client, COUNT(r) FROM Reservation r GROUP BY r.client")
    List<Object[]> countReservationsByClient();
}
