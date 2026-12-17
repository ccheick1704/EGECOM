package com.egecom.App.web;

import com.egecom.App.Dto.ClientDto;
import com.egecom.App.Dto.ClientRequest;
import com.egecom.App.service.ClientService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/clients")
@RequiredArgsConstructor
public class ClientWebController {

    private final ClientService clientService;

    @GetMapping
    public String listeClients(Model model) {
        model.addAttribute("clients", clientService.getAllClients());
        return "listeclient";
    }

    @GetMapping("/nouveau")
    public String formulaireCreation(Model model) {
        model.addAttribute("clientRequest", new ClientRequest());
        return "formulaireclient";
    }

    @GetMapping("/modifier/{id}")
    public String formulaireModification(@PathVariable Integer id, Model model) {
        ClientDto client = clientService.getClientById(id);
        ClientRequest request = new ClientRequest(
            client.getIdClient(), 
            client.getNom(), 
            client.getPrenom(), 
            client.getTelephone(), 
            client.getAdresse()
        );
        model.addAttribute("clientRequest", request);
        return "formulaireclient";
    }

    @PostMapping("/sauvegarder")
    public String sauvegarder(@ModelAttribute("clientRequest") ClientRequest request) {
        if (request.getIdClient() != null) {
            clientService.modifierClient(request.getIdClient(), request);
        } else {
            clientService.creerClient(request);
        }
        return "redirect:/clients";
    }

    @GetMapping("/supprimer/{id}")
    public String supprimer(@PathVariable Integer id) {
        clientService.supprimerClient(id);
        return "redirect:/clients";
    }
}