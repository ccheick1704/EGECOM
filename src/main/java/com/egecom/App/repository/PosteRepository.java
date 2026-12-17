package com.egecom.App.repository;

import com.egecom.App.entity.Poste;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PosteRepository extends JpaRepository<Poste, Integer> {
    // Pas besoin d'écrire de code ici !
    // Spring Data JPA génère automatiquement les méthodes :
    // save(), findAll(), findById(), deleteById(), etc.
}