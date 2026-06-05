package com.spacetravel.service;

import com.spacetravel.entity.Ticket;
import com.spacetravel.repository.ClientRepository;
import com.spacetravel.repository.PlanetRepository;
import com.spacetravel.repository.TicketRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;
import java.util.NoSuchElementException;

@Service
@Transactional
public class TicketCrudService {

    private final TicketRepository ticketRepository;
    private final ClientRepository clientRepository;
    private final PlanetRepository planetRepository;

    public TicketCrudService(TicketRepository ticketRepository,
                             ClientRepository clientRepository,
                             PlanetRepository planetRepository) {
        this.ticketRepository = ticketRepository;
        this.clientRepository = clientRepository;
        this.planetRepository = planetRepository;
    }

    public Ticket create(Ticket ticket) {
        validateTicket(ticket);
        if (ticket.getCreatedAt() == null) {
            ticket.setCreatedAt(Instant.now());
        }
        return ticketRepository.save(ticket);
    }

    @Transactional(readOnly = true)
    public Ticket findById(Long id) {
        return ticketRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Ticket not found with id: " + id));
    }

    @Transactional(readOnly = true)
    public List<Ticket> findAll() {
        return ticketRepository.findAll();
    }

    public Ticket update(Ticket ticket) {
        if (ticket.getId() == null || !ticketRepository.existsById(ticket.getId())) {
            throw new NoSuchElementException("Ticket not found with id: " + ticket.getId());
        }
        validateTicket(ticket);
        if (ticket.getCreatedAt() == null) {
            ticket.setCreatedAt(Instant.now());
        }
        return ticketRepository.save(ticket);
    }

    public void deleteById(Long id) {
        if (!ticketRepository.existsById(id)) {
            throw new NoSuchElementException("Ticket not found with id: " + id);
        }
        ticketRepository.deleteById(id);
    }

    private void validateTicket(Ticket ticket) {
        // Validate client
        if (ticket.getClient() == null || ticket.getClient().getId() == null) {
            throw new IllegalArgumentException("Client is required");
        }
        if (!clientRepository.existsById(ticket.getClient().getId())) {
            throw new IllegalArgumentException("Client not found: " + ticket.getClient().getId());
        }

        // Validate fromPlanet
        if (ticket.getFromPlanet() == null || ticket.getFromPlanet().getId() == null) {
            throw new IllegalArgumentException("FromPlanet is required");
        }
        if (!planetRepository.existsById(ticket.getFromPlanet().getId())) {
            throw new IllegalArgumentException("Planet not found: " + ticket.getFromPlanet().getId());
        }

        // Validate toPlanet
        if (ticket.getToPlanet() == null || ticket.getToPlanet().getId() == null) {
            throw new IllegalArgumentException("ToPlanet is required");
        }
        if (!planetRepository.existsById(ticket.getToPlanet().getId())) {
            throw new IllegalArgumentException("Planet not found: " + ticket.getToPlanet().getId());
        }
    }
}
