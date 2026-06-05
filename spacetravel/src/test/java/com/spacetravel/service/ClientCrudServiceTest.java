package com.spacetravel.service;

import com.spacetravel.entity.Client;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;

import static org.assertj.core.api.Assertions.*;

@SpringBootTest
@Transactional
class ClientCrudServiceTest {

    @Autowired
    private ClientCrudService clientCrudService;

    @Test
    void create_shouldPersistClient() {
        Client client = new Client("John Doe");
        Client saved = clientCrudService.create(client);

        assertThat(saved.getId()).isNotNull();
        assertThat(saved.getName()).isEqualTo("John Doe");
    }

    @Test
    void findById_shouldReturnCreatedClient() {
        Client client = clientCrudService.create(new Client("Jane Smith"));

        Client found = clientCrudService.findById(client.getId());

        assertThat(found).isNotNull();
        assertThat(found.getName()).isEqualTo("Jane Smith");
    }

    @Test
    void findAll_shouldReturnAllClients() {
        // V2 seed already inserts 10 clients
        List<Client> all = clientCrudService.findAll();
        assertThat(all).isNotEmpty();
    }

    @Test
    void update_shouldChangeClientName() {
        Client client = clientCrudService.create(new Client("Old Name"));

        client.setName("New Name");
        Client updated = clientCrudService.update(client);

        assertThat(updated.getName()).isEqualTo("New Name");
    }

    @Test
    void deleteById_shouldRemoveClient() {
        Client client = clientCrudService.create(new Client("To Delete"));
        Long id = client.getId();

        clientCrudService.deleteById(id);

        assertThatThrownBy(() -> clientCrudService.findById(id))
                .isInstanceOf(NoSuchElementException.class);
    }

    @Test
    void findById_nonExistent_shouldThrow() {
        assertThatThrownBy(() -> clientCrudService.findById(999999L))
                .isInstanceOf(NoSuchElementException.class);
    }

    @Test
    void create_withBlankName_shouldThrow() {
        assertThatThrownBy(() -> clientCrudService.create(new Client("")))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
