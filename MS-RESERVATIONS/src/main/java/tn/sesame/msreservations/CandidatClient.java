package tn.sesame.msreservations;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

/**
 * Client OpenFeign : l'appel est resolu via Eureka vers l'une des deux
 * instances de gestion-candidat (8081 ou 8082).
 */
@FeignClient(name = "gestion-candidat")
public interface CandidatClient {

    @GetMapping("/API/candidats/{id}")
    CandidatDTO getCandidatById(@PathVariable("id") Long id);
}
