package tn.sesame.msreservations;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/reservations")
@RequiredArgsConstructor
public class ReservationController {

    private final ReservationService reservationService;
    private final ReservationRepository reservationRepository;

    @GetMapping
    public List<Reservation> getAllReservations() {
        return reservationRepository.findAll();
    }

    @PostMapping
    public Reservation createReservation(
            @RequestParam Long studentId,
            @RequestParam String yearUniv,
            @RequestParam String startDate,
            @RequestParam String endDate) {

        return reservationService.createReservation(
                studentId,
                yearUniv,
                LocalDate.parse(startDate),
                LocalDate.parse(endDate)
        );
    }
}