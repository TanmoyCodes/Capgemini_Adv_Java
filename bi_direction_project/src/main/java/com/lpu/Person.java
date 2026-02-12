package com.lpu;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;

@Entity
public class Person {

    @Id
    private int id;

    private String name;
    @JoinColumn
    @OneToOne
    private Adhar adhar;
    // Getter for id
    public int getId() {
        return id;
    }

    // Setter for id
    public void setId(int id) {
        this.id = id;
    }

    // Getter for name
    public String getName() {
        return name;
    }

    // Setter for name
    public void setName(String name) {
        this.name = name;
    }

    // Getter for adhar
    public Adhar getAdhar() {
        return adhar;
    }

    // Setter for adhar
    public void setAdhar(Adhar adhar) {
        this.adhar = adhar;
    }
}
