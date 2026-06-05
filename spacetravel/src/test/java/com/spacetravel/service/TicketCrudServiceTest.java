package com.spacetravel.service;

import com.spacetravel.entity.Client;
import com.spacetravel.entity.Planet;
import com.spacetravel.entity.Ticket;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;

import static org.assertj.core.api.Assertions.*;

@SpringBootTest
@Transactional
class TicketCrudServiceTest {

    @Autowired
    private TicketCrudService ticketCrudService;

    @Autowired
    private ClientCrudService clientCrudService;

    @Autowired
    private PlanetCrudService planetCrudService;

    private Client savedClient;
    private Planet savedFrom;
    private Planet savedTo;

    @BeforeEach
    void setUp() {
        savedClient = clientCrudService.create(new Client("Test Passenger"));
        savedFrom = planetCrudService.create(new Planet("TESTFROM", "Test From Planet"));
        savedTo = planetCrudService.create(new Planet("TESTTO", "Test To Planet"));
    }

    @Test
    void create_withValidData_shouldPersistTicket() {
        Ticket ticket = new Ticket();
        ticket.setClient(savedClient);
        ticket.setFromPlanet(savedFrom);
        ticket.setToPlanet(savedTo);

        Ticket saved = ticketCrudService.create(ticket);

        assertThat(saved.getId()).isNotNull();
        assertThat(saved.getCreatedAt()).isNotNull();
    }

    @Test
    void findById_shouldReturnCreatedTicket() {
        Ticket ticket = new Ticket(savedClient, savedFrom, savedTo);
        Ticket saved = ticketCrudService.create(ticket);

        Ticket found = ticketCrudService.findById(saved.getId());

        assertThat(found).isNotNull();
        assertThat(found.getId()).isEqualTo(saved.getId());
    }

    @Test
    void findAll_shouldReturnNonEmptyList() {
        // V2 seed inserts 10 tickets
        List<Ticket> all = ticketCrudService.findAll();
        assertThat(all).isNotEmpty();
    }

    @Test
    void update_shouldModifyTicket() {
        Ticket ticket = ticketCrudService.create(new Ticket(savedClient, savedFrom, savedTo));
        Planet newDest = planetCrudService.create(new Planet("NEWDEST", "New Destination"));

        ticket.setToPlanet(newDest);
        Ticket updated = ticketCrudService.update(ticket);

        assertThat(updated.getToPlanet().getId()).isEqualTo("NEWDEST");
    }

    @Test
    void delete_shouldRemoveTicket() {
        Ticket ticket = ticketCrudService.create(new Ticket(savedClient, savedFrom, savedTo));
        Long id = ticket.getId();

        ticketCrudService.deleteById(id);

        assertThatThrownBy(() -> ticketCrudService.findById(id))
                .isInstanceOf(NoSuchElementException.class);
    }

    // ===== Validation tests =====

    @Test
    void create_withNullClient_shouldThrow() {
        Ticket ticket = new Ticket();
        ticket.setClient(null);
        ticket.setFromPlanet(savedFrom);
        ticket.setToPlanet(savedTo);

        assertThatThrownBy(() -> ticketCrudService.create(ticket))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Client");
    }

    @Test
    void create_withNonExistentClientId_shouldThrow() {
        Client ghost = new Client("Ghost");
        ghost.setId(999999L);

        Ticket ticket = new Ticket();
        ticket.setClient(ghost);
        ticket.setFromPlanet(savedFrom);
        ticket.setToPlanet(savedTo);

        assertThatThrownBy(() -> ticketCrudService.create(ticket))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Client not found");
    }

    @Test
    void create_withNullFromPlanet_shouldThrow() {
        Ticket ticket = new Ticket();
        ticket.setClient(savedClient);
        ticket.setFromPlanet(null);
        ticket.setToPlanet(savedTo);

        assertThatThrownBy(() -> ticketCrudService.create(ticket))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("FromPlanet");
    }

    @Test
    void create_withNonExistentPlanetId_shouldThrow() {
        Planet ghost = new Planet();
        ghost.setId("GHOSTPLANET");

        Ticket ticket = new Ticket();
        ticket.setClient(savedClient);
        ticket.setFromPlanet(ghost);
        ticket.setToPlanet(savedTo);

        assertThatThrownBy(() -> ticketCrudService.create(ticket))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Planet not found");
    }

    @Test
    void create_withNullToPlanet_shouldThrow() {
        Ticket ticket = new Ticket();
        ticket.setClient(savedClient);
        ticket.setFromPlanet(savedFrom);
        ticket.setToPlanet(null);

        assertThatThrownBy(() -> ticketCrudService.create(ticket))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("ToPlanet");
    }
}
