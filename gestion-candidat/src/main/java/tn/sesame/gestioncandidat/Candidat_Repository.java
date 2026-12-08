package tn.sesame.gestioncandidat;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Candidat_Repository extends JpaRepository<Candidat, Long> {
}