package com.egecom.App.web;

import com.egecom.App.Dto.RoleDto;
import com.egecom.App.Dto.RoleRequest;
import com.egecom.App.service.RoleService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/roles")
@RequiredArgsConstructor
public class RoleWebController {

    private final RoleService roleService;

    @GetMapping
    public String listeRoles(Model model) {
        model.addAttribute("roles", roleService.getAllRoles());
        return "listerole";
    }

    @GetMapping("/nouveau")
    public String formulaireCreation(Model model) {
        model.addAttribute("roleRequest", new RoleRequest());
        return "formulairerole";
    }

    @GetMapping("/modifier/{id}")
    public String formulaireModification(@PathVariable Integer id, Model model) {
        RoleDto role = roleService.getRoleById(id);
        RoleRequest request = new RoleRequest();
        request.setIdRole(role.getIdRole());
        request.setNom(role.getNom());
        model.addAttribute("roleRequest", request);
        return "formulairerole";
    }

    @PostMapping("/sauvegarder")
    public String sauvegarder(@ModelAttribute("roleRequest") RoleRequest request) {
        if (request.getIdRole() != null) {
            roleService.modifierRole(request.getIdRole(), request);
        } else {
            roleService.creerRole(request);
        }
        return "redirect:/roles";
    }

    @GetMapping("/supprimer/{id}")
    public String supprimer(@PathVariable Integer id) {
        roleService.supprimerRole(id);
        return "redirect:/roles";
    }
}