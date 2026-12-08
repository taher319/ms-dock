package tn.sesame.msreservations;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.*;

import java.util.Date;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@JsonIgnoreProperties(ignoreUnknown = true)
public class CandidatDTO {

    // Les noms doivent correspondre aux champs de Candidat (cote gestion-candidat).
    private Long idClient;
    private String nom;
    private String prenom;
    private Date dateNaissance;
    private String email;
}
