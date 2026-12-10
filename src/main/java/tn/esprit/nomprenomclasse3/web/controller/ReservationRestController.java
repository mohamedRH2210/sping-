package tn.esprit.nomprenomclasse3.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.nomprenomclasse3.Domain.Reservation;
import tn.esprit.nomprenomclasse3.Services.IReservationService;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("reservations")
@Tag(name = "Reservation")
public class ReservationRestController {
    private final IReservationService reservationService;

    @PostMapping("client/{clientId}/vehicule/{vehiculeId}")
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Créer une réservation pour un client et un véhicule donnés")
    @ApiResponse(responseCode = "201", description = "Réservation créée")
    @ApiResponse(responseCode = "404", description = "Client ou véhicule introuvable")
    public Reservation creer(@PathVariable Long clientId, @PathVariable Long vehiculeId,
                             @RequestBody Reservation reservation) {
        return reservationService.creerReservation(clientId, vehiculeId, reservation);
    }

    @GetMapping
    public List<Reservation> findAll() {
        return reservationService.findAll();
    }

    @GetMapping("{id}")
    public Reservation get(@PathVariable Long id) {
        return reservationService.getReservation(id);
    }

    @GetMapping("avant/{date}")
    @Operation(summary = "Lister les reservations dont la date de debut est avant la date donnee (format AAAA-MM-JJ)")
    public List<Reservation> getResParDate(
            @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return reservationService.getResParDate(date);
    }
}
