package com.egecom.App.repository;

import com.egecom.App.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RoleRepository extends JpaRepository<Role, Integer> {
    // Spring Data JPA génère automatiquement les méthodes de base
}