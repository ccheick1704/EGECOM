package com.egecom.App.service;

import com.egecom.App.Dto.RoleDto;
import com.egecom.App.Dto.RoleRequest;
import com.egecom.App.entity.Role;
import com.egecom.App.repository.RoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RoleService {

    private final RoleRepository roleRepository;

    // 1. CRÉER
    @Transactional
    public RoleDto creerRole(RoleRequest request) {
        Role role = new Role();
        role.setNom(request.getNom());
        Role saved = roleRepository.save(role);
        roleRepository.flush();
        return convertirEnDto(saved);
    }

    // 2. LISTER
    @Transactional(readOnly = true)
    public List<RoleDto> getAllRoles() {
        return roleRepository.findAll().stream()
                .map(this::convertirEnDto)
                .collect(Collectors.toList());
    }

    // 3. RÉCUPÉRER PAR ID
    @Transactional(readOnly = true)
    public RoleDto getRoleById(Integer id) {
        Role role = roleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Rôle introuvable"));
        return convertirEnDto(role);
    }

    // 4. MODIFIER (C'est ce qui manque sûrement)
    @Transactional
    public RoleDto modifierRole(Integer id, RoleRequest request) {
        Role role = roleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Rôle introuvable"));
        role.setNom(request.getNom());
        Role saved = roleRepository.save(role);
        roleRepository.flush();
        return convertirEnDto(saved);
    }

    // 5. SUPPRIMER (Et ceci aussi)
    @Transactional
    public void supprimerRole(Integer id) {
        roleRepository.deleteById(id);
        roleRepository.flush();
    }

    // MAPPER
    private RoleDto convertirEnDto(Role role) {
        RoleDto dto = new RoleDto();
        dto.setIdRole(role.getIdRole());
        dto.setNom(role.getNom());
        return dto;
    }
}