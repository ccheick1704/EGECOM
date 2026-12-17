package com.egecom.App.service;

import com.egecom.App.Dto.ClientDto;
import com.egecom.App.Dto.ClientRequest;
import com.egecom.App.entity.Client;
import com.egecom.App.repository.ClientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ClientService {

    private final ClientRepository clientRepository;

    @Transactional
    public ClientDto creerClient(ClientRequest request) {
        Client client = new Client();
        client.setNom(request.getNom());
        client.setPrenom(request.getPrenom());
        client.setTelephone(request.getTelephone());
        client.setAdresse(request.getAdresse());
        
        Client saved = clientRepository.save(client);
        clientRepository.flush();
        return convertirEnDto(saved);
    }

    @Transactional(readOnly = true)
    public List<ClientDto> getAllClients() {
        return clientRepository.findAll().stream()
                .map(this::convertirEnDto)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public ClientDto getClientById(Integer id) {
        Client client = clientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Client introuvable"));
        return convertirEnDto(client);
    }

    @Transactional
    public ClientDto modifierClient(Integer id, ClientRequest request) {
        Client client = clientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Client introuvable"));
        
        client.setNom(request.getNom());
        client.setPrenom(request.getPrenom());
        client.setTelephone(request.getTelephone());
        client.setAdresse(request.getAdresse());
        
        Client saved = clientRepository.save(client);
        clientRepository.flush();
        return convertirEnDto(saved);
    }

    @Transactional
    public void supprimerClient(Integer id) {
        clientRepository.deleteById(id);
        clientRepository.flush();
    }

    private ClientDto convertirEnDto(Client client) {
        ClientDto dto = new ClientDto();
        dto.setIdClient(client.getIdClient());
        dto.setNom(client.getNom());
        dto.setPrenom(client.getPrenom());
        dto.setTelephone(client.getTelephone());
        dto.setAdresse(client.getAdresse());
        return dto;
    }
}