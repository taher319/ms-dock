package tn.sesame.gestioncandidat;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/API/candidats")
public class CandidatResource {

    @Autowired
    private Candidat_Repository candidatRepository;   // use the exact name of your repository
	

    // Port de l'instance en cours (8081 ou 8082)
    @org.springframework.beans.factory.annotation.Value("${server.port}")
    private String port;

    // Permet de voir quelle instance a repondu
    @GetMapping("/instance")
    public String instance() {
        return "Reponse de l'instance sur le port " + port;
    }
    @PostMapping
    public Candidat create(@RequestBody Candidat candidat) {
        return candidatRepository.save(candidat);
    }

    @GetMapping
    public List<Candidat> getAll() {
        return candidatRepository.findAll();
    }

    // Utilise par MS-RESERVATIONS via OpenFeign (client : gestion-candidat)
    @GetMapping("/{id}")
    public Candidat getById(@PathVariable("id") Long id) {
        return candidatRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Candidat introuvable : " + id));
    }
}