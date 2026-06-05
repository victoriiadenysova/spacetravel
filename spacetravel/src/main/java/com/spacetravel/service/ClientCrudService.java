package com.spacetravel.service;

import com.spacetravel.entity.Client;
import com.spacetravel.repository.ClientRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;

@Service
@Transactional
public class ClientCrudService {

    private final ClientRepository clientRepository;

    public ClientCrudService(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    public Client create(Client client) {
        if (client.getName() == null || client.getName().isBlank()) {
            throw new IllegalArgumentException("Client name must not be blank");
        }
        return clientRepository.save(client);
    }

    @Transactional(readOnly = true)
    public Client findById(Long id) {
        return clientRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Client not found with id: " + id));
    }

    @Transactional(readOnly = true)
    public List<Client> findAll() {
        return clientRepository.findAll();
    }

    public Client update(Client client) {
        if (client.getId() == null || !clientRepository.existsById(client.getId())) {
            throw new NoSuchElementException("Client not found with id: " + client.getId());
        }
        if (client.getName() == null || client.getName().isBlank()) {
            throw new IllegalArgumentException("Client name must not be blank");
        }
        return clientRepository.save(client);
    }

    public void deleteById(Long id) {
        if (!clientRepository.existsById(id)) {
            throw new NoSuchElementException("Client not found with id: " + id);
        }
        clientRepository.deleteById(id);
    }
}
