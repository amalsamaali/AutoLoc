package tn.esprit.autoloc.service;

import tn.esprit.autoloc.dto.ReservationResponseDto;
import tn.esprit.autoloc.entity.Reservation;
import java.time.LocalDate;
import java.util.List;

public interface IReservationService {
    Reservation create(Reservation entite);
    Reservation findById(Long id);
    List<Reservation> findAll();
    Reservation update(Long id, Reservation entite);
    void deleteById(Long id);

    List<ReservationResponseDto> getAllReservations();

    List<Reservation> getReservationsByClient(Long idClient);

    List<ReservationResponseDto> getReservationsDebutApres(LocalDate date);

    List<Object[]> countReservationsByClient();
}
