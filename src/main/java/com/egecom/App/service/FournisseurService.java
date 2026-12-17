package com.egecom.App.service;

import com.egecom.App.Dto.FournisseurDto;
import com.egecom.App.Dto.FournisseurRequest;
import com.egecom.App.entity.Fournisseur;
import com.egecom.App.repository.FournisseurRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class FournisseurService {
    
    private final FournisseurRepository repository;

    @Transactional
    public void sauvegarder(FournisseurRequest req) {
        Fournisseur f = req.getIdFournisseur() != null ? 
            repository.findById(req.getIdFournisseur()).orElseThrow() : new Fournisseur();
        f.setNom(req.getNom());
        f.setPrenom(req.getPrenom());
        f.setContact(req.getContact());
        repository.save(f);
    }

    @Transactional(readOnly = true)
    public List<FournisseurDto> getAll() { 
        return repository.findAll().stream()
                .map(this::convertirEnDto)
                .collect(Collectors.toList());
    }
    
    @Transactional(readOnly = true)
    public FournisseurDto getById(Integer id) { 
        Fournisseur f = repository.findById(id).orElseThrow();
        return convertirEnDto(f);
    }
    
    @Transactional
    public void supprimer(Integer id) { 
        repository.deleteById(id); 
    }

    private FournisseurDto convertirEnDto(Fournisseur f) {
        return new FournisseurDto(f.getIdFournisseur(), f.getNom(), f.getPrenom(), f.getContact());
    }
}