package com.lpu;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;

@Entity
public class Adhar {

    @Id
    private int id;

    private String location;

    @OneToOne(mappedBy = "adhar")
    private Person person;

    // Getter for id
    public int getId() {
        return id;
    }

    // Setter for id
    public void setId(int id) {
        this.id = id;
    }

    // Getter for location
    public String getLocation() {
        return location;
    }

    // Setter for location
    public void setLocation(String location) {
        this.location = location;
    }

    // Getter for person
    public Person getPerson() {
        return person;
    }

    // Setter for person
    public void setPerson(Person person) {
        this.person = person;
    }
}
