package com.egecom.App.service;

import com.egecom.App.Dto.PosteDto;
import com.egecom.App.Dto.PosteRequest;
import com.egecom.App.entity.Poste;
import com.egecom.App.repository.PosteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PosteService {

    private final PosteRepository posteRepository;

    @Transactional
    public PosteDto creerPoste(PosteRequest request) {
        // 1. Création de l'entité
        Poste poste = new Poste();
        poste.setLibelle(request.getLibelle());
        poste.setType(request.getType());

        // 2. Sauvegarde
        Poste posteSauvegarde = posteRepository.save(poste);

        // 3. Conversion en DTO
        return convertirEnDto(posteSauvegarde);
    }
    
    // Récupérer un poste par son ID
    @Transactional(readOnly = true)
    public PosteDto getPosteById(Integer id) {
        Poste poste = posteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Poste introuvable"));
        return convertirEnDto(poste);
    }

    // Modifier un poste
    @Transactional
    public PosteDto modifierPoste(Integer id, PosteRequest request) {
        Poste poste = posteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Poste introuvable"));
        poste.setLibelle(request.getLibelle());
        poste.setType(request.getType());
        return convertirEnDto(posteRepository.save(poste));
    }

    // Supprimer un poste
    @Transactional
    public void supprimerPoste(Integer id) {
        posteRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public List<PosteDto> getAllPostes() {
        return posteRepository.findAll()
                .stream()
                .map(this::convertirEnDto)
                .collect(Collectors.toList());
    }

    // Mapper
    private PosteDto convertirEnDto(Poste poste) {
        PosteDto dto = new PosteDto();
        dto.setIdPoste(poste.getIdPoste());
        dto.setLibelle(poste.getLibelle());
        dto.setType(poste.getType());
        return dto;
    }
}