package tn.esprit.nomprenomclasse3.Services;

import tn.esprit.nomprenomclasse3.Domain.Reservation;

import java.time.LocalDate;
import java.util.List;

public interface IReservationService {
    Reservation creerReservation(Long clientId, Long vehiculeId, Reservation reservation);
    Reservation getReservation(Long id);
    List<Reservation> findAll();
    List<Reservation> getResParDate(LocalDate date);
}
