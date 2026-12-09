package org.example;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Geschenk {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // automatische Generierung der ID
    private int id;
    private String name;
    private String geschenk;

    public Geschenk(String name, String geschenk) {
        this.name = name;
        this.geschenk = geschenk;
    }

    public Geschenk() {

    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getGeschenk() {
        return geschenk;
    }

    public void setGeschenk(String geschenk) {
        this.geschenk = geschenk;
    }

    @Override
    public String toString() {
        return "Geschenkverwaltung{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", geschenk='" + geschenk + '\'' +
                '}';
    }
}
