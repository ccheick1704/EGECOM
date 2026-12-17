package com.egecom.App.repository;

import com.egecom.App.entity.TypePoteau;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TypePoteauRepository extends JpaRepository<TypePoteau, Integer> {
    // Spring Data JPA fournit automatiquement :
    // save(), findAll(), findById(), deleteById(), etc.
}