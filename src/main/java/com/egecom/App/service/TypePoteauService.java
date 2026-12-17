package com.egecom.App.service;

import com.egecom.App.Dto.TypePoteauDto;
import com.egecom.App.Dto.TypePoteauRequest;
import com.egecom.App.entity.TypePoteau;
import com.egecom.App.repository.TypePoteauRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TypePoteauService {

    private final TypePoteauRepository typePoteauRepository;

    @Transactional
    public TypePoteauDto creerTypePoteau(TypePoteauRequest request) {
        TypePoteau typePoteau = new TypePoteau();
        typePoteau.setLongueur(request.getLongueur());
        typePoteau.setCharge(request.getCharge());
        typePoteau.setSerie(request.getSerie().toUpperCase());
        
        // Génération automatique du code
        String code = request.getLongueur() + "/" + request.getCharge() + request.getSerie().toUpperCase();
        typePoteau.setCodeType(code);

        TypePoteau saved = typePoteauRepository.save(typePoteau);
        typePoteauRepository.flush(); // Force l'écriture
        return convertirEnDto(saved);
    }

    @Transactional(readOnly = true)
    public List<TypePoteauDto> getAllTypesPoteaux() {
        return typePoteauRepository.findAll()
                .stream()
                .map(this::convertirEnDto)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public TypePoteauDto getTypePoteauById(Integer id) {
        TypePoteau typePoteau = typePoteauRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Type de poteau introuvable"));
        return convertirEnDto(typePoteau);
    }

    @Transactional
    public TypePoteauDto modifierTypePoteau(Integer id, TypePoteauRequest request) {
        TypePoteau typePoteau = typePoteauRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Type de poteau introuvable"));
        
        typePoteau.setLongueur(request.getLongueur());
        typePoteau.setCharge(request.getCharge());
        typePoteau.setSerie(request.getSerie().toUpperCase());
        
        // Regénération du code
        String code = request.getLongueur() + "/" + request.getCharge() + request.getSerie().toUpperCase();
        typePoteau.setCodeType(code);

        TypePoteau saved = typePoteauRepository.save(typePoteau);
        typePoteauRepository.flush();
        return convertirEnDto(saved);
    }

    @Transactional
    public void supprimerTypePoteau(Integer id) {
        typePoteauRepository.deleteById(id);
        typePoteauRepository.flush();
    }

    private TypePoteauDto convertirEnDto(TypePoteau typePoteau) {
        TypePoteauDto dto = new TypePoteauDto();
        dto.setIdType(typePoteau.getIdType());
        dto.setLongueur(typePoteau.getLongueur());
        dto.setCharge(typePoteau.getCharge());
        dto.setSerie(typePoteau.getSerie());
        dto.setCodeType(typePoteau.getCodeType());
        return dto;
    }
}