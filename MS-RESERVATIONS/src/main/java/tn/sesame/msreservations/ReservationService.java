package tn.sesame.msreservations;

import feign.FeignException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class ReservationService {

    private final CandidatClient candidatClient;
    private final ReservationRepository reservationRepository;

    public Reservation createReservation(Long candidatId, String yearUniv, LocalDate startDate, LocalDate endDate) {
        // 1. Verifier que le candidat existe via OpenFeign (equilibre entre 8081 et 8082)
        CandidatDTO candidat;
        try {
            candidat = candidatClient.getCandidatById(candidatId);
        } catch (FeignException.NotFound e) {
            throw new StudentNotFoundException(candidatId);
        }

        System.out.println("Candidat recu de gestion-candidat : " + candidat);

        // 2. Creer la reservation
        Reservation res = new Reservation();
        res.setStudentId(candidatId);
        res.setStartDate(startDate);
        res.setEndDate(endDate);
        res.setEstValide(true);

        // 3. Sauvegarder
        return reservationRepository.save(res);
    }
}
