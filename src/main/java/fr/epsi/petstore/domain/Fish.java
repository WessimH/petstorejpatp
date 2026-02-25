package fr.epsi.petstore.domain;

import fr.epsi.petstore.domain.enums.FishLivEnv;
import jakarta.persistence.*;

import java.time.LocalDate;

/**
 * Poisson : spécialisation de Animal.
 */
@Entity
@Table(name = "fish")
public class Fish extends Animal {

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private FishLivEnv livingEnv;

    public Fish() {
        // Constructeur vide requis par JPA
    }

    public Fish(LocalDate birth, String colour, FishLivEnv livingEnv) {
        super(birth, colour);
        this.livingEnv = livingEnv;
    }

    public FishLivEnv getLivingEnv() {
        return livingEnv;
    }

    public void setLivingEnv(FishLivEnv livingEnv) {
        this.livingEnv = livingEnv;
    }

    @Override
    public String toString() {
        return super.toString().replace("}", "") + ", livingEnv=" + livingEnv + "}";
    }
}
