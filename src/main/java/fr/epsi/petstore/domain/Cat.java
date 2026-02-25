package fr.epsi.petstore.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import java.time.LocalDate;

/**
 * Chat : spécialisation de Animal.
 */
@Entity
@Table(name = "cat")
public class Cat extends Animal {

    @Column(nullable = false, unique = true)
    private String chipId;

    public Cat() {
        // Constructeur vide requis par JPA
    }

    public Cat(LocalDate birth, String colour, String chipId) {
        super(birth, colour);
        this.chipId = chipId;
    }

    public String getChipId() {
        return chipId;
    }

    public void setChipId(String chipId) {
        this.chipId = chipId;
    }

    @Override
    public String toString() {
        return super.toString().replace("}", "") + ", chipId='" + chipId + "'}";
    }
}
