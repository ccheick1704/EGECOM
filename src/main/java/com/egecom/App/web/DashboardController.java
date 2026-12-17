package com.egecom.App.web;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    @GetMapping("/")
    public String accueil() {
        return "redirect:/dashboard"; // Redirige vers le dashboard
    }

    @GetMapping("/dashboard")
    public String dashboard(Authentication authentication, Model model) {
        // On récupère le nom de l'utilisateur connecté
        String nomUtilisateur = authentication.getName();
        model.addAttribute("nomUtilisateur", nomUtilisateur);
        
        return "dashboard";
    }
}