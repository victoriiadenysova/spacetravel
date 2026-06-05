package com.spacetravel.service;

import com.spacetravel.entity.Planet;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;

import static org.assertj.core.api.Assertions.*;

@SpringBootTest
@Transactional
class PlanetCrudServiceTest {

    @Autowired
    private PlanetCrudService planetCrudService;

    @Test
    void create_shouldPersistPlanet() {
        Planet planet = new Planet("NEPTUNE", "Neptune");
        Planet saved = planetCrudService.create(planet);

        assertThat(saved.getId()).isEqualTo("NEPTUNE");
        assertThat(saved.getName()).isEqualTo("Neptune");
    }

    @Test
    void findById_shouldReturnCreatedPlanet() {
        planetCrudService.create(new Planet("PLUTO", "Pluto"));

        Planet found = planetCrudService.findById("PLUTO");

        assertThat(found).isNotNull();
        assertThat(found.getName()).isEqualTo("Pluto");
    }

    @Test
    void findAll_shouldReturnAllPlanets() {
        // V2 seed inserts 5 planets
        List<Planet> all = planetCrudService.findAll();
        assertThat(all).hasSizeGreaterThanOrEqualTo(5);
    }

    @Test
    void update_shouldChangePlanetName() {
        planetCrudService.create(new Planet("MERCURY", "Mercury"));
        Planet planet = planetCrudService.findById("MERCURY");

        planet.setName("Mercury Updated");
        Planet updated = planetCrudService.update(planet);

        assertThat(updated.getName()).isEqualTo("Mercury Updated");
    }

    @Test
    void deleteById_shouldRemovePlanet() {
        planetCrudService.create(new Planet("URANUS", "Uranus"));

        planetCrudService.deleteById("URANUS");

        assertThatThrownBy(() -> planetCrudService.findById("URANUS"))
                .isInstanceOf(NoSuchElementException.class);
    }

    @Test
    void findById_nonExistent_shouldThrow() {
        assertThatThrownBy(() -> planetCrudService.findById("NONEXISTENT"))
                .isInstanceOf(NoSuchElementException.class);
    }

    @Test
    void create_withInvalidId_shouldThrow() {
        assertThatThrownBy(() -> planetCrudService.create(new Planet("mars", "Mars lowercase")))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void create_withBlankName_shouldThrow() {
        assertThatThrownBy(() -> planetCrudService.create(new Planet("COMET1", "")))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
