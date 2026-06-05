package com.spacetravel.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Entity
@Table(name = "planet")
public class Planet {

    @Id
    @Column(length = 50)
    @Pattern(regexp = "[A-Z0-9]+")
    private String id;

    @Column(nullable = false, length = 500)
    @Size(min = 1, max = 500)
    private String name;

    @OneToMany(mappedBy = "fromPlanet")
    private List<Ticket> ticketsFrom = new ArrayList<>();

    @OneToMany(mappedBy = "toPlanet")
    private List<Ticket> ticketsTo = new ArrayList<>();

    public Planet() {}

    public Planet(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Ticket> getTicketsFrom() {
        return ticketsFrom;
    }

    public void setTicketsFrom(List<Ticket> ticketsFrom) {
        this.ticketsFrom = ticketsFrom;
    }

    public List<Ticket> getTicketsTo() {
        return ticketsTo;
    }

    public void setTicketsTo(List<Ticket> ticketsTo) {
        this.ticketsTo = ticketsTo;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Planet)) return false;
        Planet planet = (Planet) o;
        return Objects.equals(id, planet.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Planet{id='" + id + "', name='" + name + "'}";
    }
}
