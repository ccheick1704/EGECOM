package com.egecom.App.web;

import com.egecom.App.Dto.FournisseurDto;
import com.egecom.App.Dto.FournisseurRequest;
import com.egecom.App.service.FournisseurService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/fournisseurs")
@RequiredArgsConstructor
public class FournisseurWebController {

    private final FournisseurService fournisseurService;

    // 1. LISTER LES FOURNISSEURS
    @GetMapping
    public String listeFournisseurs(Model model) {
        model.addAttribute("fournisseurs", fournisseurService.getAll());
        return "listefournisseur";
    }

    // 2. AFFICHER LE FORMULAIRE DE CRÉATION
    @GetMapping("/nouveau")
    public String formulaireCreation(Model model) {
        model.addAttribute("fournisseurRequest", new FournisseurRequest());
        return "formulairefournisseur";
    }

    // 3. AFFICHER LE FORMULAIRE DE MODIFICATION
    @GetMapping("/modifier/{id}")
    public String formulaireModification(@PathVariable Integer id, Model model) {
        FournisseurDto fournisseur = fournisseurService.getById(id);
        
        // On transfère les données du DTO vers le Request pour pré-remplir le formulaire
        FournisseurRequest request = new FournisseurRequest(
            fournisseur.getIdFournisseur(),
            fournisseur.getNom(),
            fournisseur.getPrenom(),
            fournisseur.getContact()
        );
        
        model.addAttribute("fournisseurRequest", request);
        return "formulairefournisseur";
    }

    // 4. SAUVEGARDER (Création ou Modification)
    @PostMapping("/sauvegarder")
    public String sauvegarder(@ModelAttribute("fournisseurRequest") FournisseurRequest request) {
        fournisseurService.sauvegarder(request);
        return "redirect:/fournisseurs";
    }

    // 5. SUPPRIMER
    @GetMapping("/supprimer/{id}")
    public String supprimer(@PathVariable Integer id) {
        fournisseurService.supprimer(id);
        return "redirect:/fournisseurs";
    }
}