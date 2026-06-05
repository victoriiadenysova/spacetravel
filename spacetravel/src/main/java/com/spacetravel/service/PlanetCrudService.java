package com.spacetravel.service;

import com.spacetravel.entity.Planet;
import com.spacetravel.repository.PlanetRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;

@Service
@Transactional
public class PlanetCrudService {

    private final PlanetRepository planetRepository;

    public PlanetCrudService(PlanetRepository planetRepository) {
        this.planetRepository = planetRepository;
    }

    public Planet create(Planet planet) {
        if (planet.getId() == null || planet.getId().isBlank()) {
            throw new IllegalArgumentException("Planet id must not be blank");
        }
        if (!planet.getId().matches("[A-Z0-9]+")) {
            throw new IllegalArgumentException("Planet id must contain only uppercase Latin letters and digits");
        }
        if (planet.getName() == null || planet.getName().isBlank()) {
            throw new IllegalArgumentException("Planet name must not be blank");
        }
        return planetRepository.save(planet);
    }

    @Transactional(readOnly = true)
    public Planet findById(String id) {
        return planetRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Planet not found with id: " + id));
    }

    @Transactional(readOnly = true)
    public List<Planet> findAll() {
        return planetRepository.findAll();
    }

    public Planet update(Planet planet) {
        if (planet.getId() == null || !planetRepository.existsById(planet.getId())) {
            throw new NoSuchElementException("Planet not found with id: " + planet.getId());
        }
        if (planet.getName() == null || planet.getName().isBlank()) {
            throw new IllegalArgumentException("Planet name must not be blank");
        }
        return planetRepository.save(planet);
    }

    public void deleteById(String id) {
        if (!planetRepository.existsById(id)) {
            throw new NoSuchElementException("Planet not found with id: " + id);
        }
        planetRepository.deleteById(id);
    }
}
