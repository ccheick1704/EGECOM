package com.egecom.App.repository;

import com.egecom.App.entity.Utilisateur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface UtilisateurRepository extends JpaRepository<Utilisateur, Integer> {
    // Très utile pour le futur module de connexion (Spring Security)
    Optional<Utilisateur> findByNomUtilisateur(String nomUtilisateur);
}