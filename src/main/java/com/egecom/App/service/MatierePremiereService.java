package com.egecom.App.service;

import com.egecom.App.Dto.MatierePremiereDto;
import com.egecom.App.Dto.MatierePremiereRequest;
import com.egecom.App.entity.MatierePremiere;
import com.egecom.App.repository.MatierePremiereRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class MatierePremiereService {
    
    private final MatierePremiereRepository repository;

    @Transactional
    public void sauvegarder(MatierePremiereRequest req) {
        MatierePremiere m = req.getIdMatiere() != null ? 
            repository.findById(req.getIdMatiere()).orElseThrow() : new MatierePremiere();
        m.setDesignation(req.getDesignation());
        m.setUnite(req.getUnite());
        m.setStockActuel(req.getStockActuel() != null ? req.getStockActuel() : BigDecimal.ZERO);
        repository.save(m);
    }

    @Transactional(readOnly = true)
    public List<MatierePremiereDto> getAll() { 
        return repository.findAll().stream()
                .map(this::convertirEnDto)
                .collect(Collectors.toList());
    }
    
    @Transactional(readOnly = true)
    public MatierePremiereDto getById(Integer id) { 
        MatierePremiere m = repository.findById(id).orElseThrow();
        return convertirEnDto(m);
    }
    
    @Transactional
    public void supprimer(Integer id) { 
        repository.deleteById(id); 
    }

    private MatierePremiereDto convertirEnDto(MatierePremiere m) {
        return new MatierePremiereDto(m.getIdMatiere(), m.getDesignation(), m.getUnite(), m.getStockActuel());
    }
}