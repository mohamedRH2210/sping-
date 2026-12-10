package tn.esprit.nomprenomclasse3.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.nomprenomclasse3.Domain.Reservation;

import java.time.LocalDate;
import java.util.List;

public interface IReservationRepository extends JpaRepository<Reservation, Long> {

    List<Reservation> findByClientEmail(String email);
    @Query("SELECT res FROM Reservation res WHERE res.dateDebut < :date")
    List<Reservation> afficherLesReseervationPArDate(@Param("date") LocalDate date);
}