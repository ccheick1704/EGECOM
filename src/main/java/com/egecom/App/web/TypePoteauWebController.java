package com.egecom.App.web;

import com.egecom.App.Dto.TypePoteauDto;
import com.egecom.App.Dto.TypePoteauRequest;
import com.egecom.App.service.TypePoteauService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/typepoteaux")
@RequiredArgsConstructor
public class TypePoteauWebController {

    private final TypePoteauService typePoteauService;

    @GetMapping
    public String listeTypePoteaux(Model model) {
        model.addAttribute("typesPoteaux", typePoteauService.getAllTypesPoteaux());
        return "listetypepoteau";
    }

    @GetMapping("/nouveau")
    public String formulaireCreation(Model model) {
        model.addAttribute("typePoteauRequest", new TypePoteauRequest());
        return "formulairetypepoteau";
    }

    @GetMapping("/modifier/{id}")
    public String formulaireModification(@PathVariable Integer id, Model model) {
        TypePoteauDto typePoteau = typePoteauService.getTypePoteauById(id);
        
        TypePoteauRequest request = new TypePoteauRequest();
        request.setIdType(typePoteau.getIdType());
        request.setLongueur(typePoteau.getLongueur());
        request.setCharge(typePoteau.getCharge());
        request.setSerie(typePoteau.getSerie());

        model.addAttribute("typePoteauRequest", request);
        return "formulairetypepoteau";
    }

    @PostMapping("/sauvegarder")
    public String sauvegarder(@ModelAttribute("typePoteauRequest") TypePoteauRequest request) {
        if (request.getIdType() != null) {
            typePoteauService.modifierTypePoteau(request.getIdType(), request);
        } else {
            typePoteauService.creerTypePoteau(request);
        }
        return "redirect:/typepoteaux";
    }

    @GetMapping("/supprimer/{id}")
    public String supprimer(@PathVariable Integer id) {
        typePoteauService.supprimerTypePoteau(id);
        return "redirect:/typepoteaux";
    }
}