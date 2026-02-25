package fr.epsi.petstore.domain;

import jakarta.persistence.*;

import java.time.LocalDate;

/**
 * Classe mère pour les animaux.
 * Stratégie d'héritage demandée : JOINED (1 table par classe).
 */
@Entity
@Table(name = "animal")
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class Animal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate birth;

    private String colour;

    @ManyToOne
    @JoinColumn(name = "pet_store_id")
    private PetStore petStore;

    protected Animal() {
        // Constructeur vide requis par JPA
    }

    protected Animal(LocalDate birth, String colour) {
        this.birth = birth;
        this.colour = colour;
    }

    // --- Getters / Setters ---

    public Long getId() {
        return id;
    }

    public LocalDate getBirth() {
        return birth;
    }

    public void setBirth(LocalDate birth) {
        this.birth = birth;
    }

    public String getColour() {
        return colour;
    }

    public void setColour(String colour) {
        this.colour = colour;
    }

    public PetStore getPetStore() {
        return petStore;
    }

    /**
     * Setter "intelligent" pour garder la relation bidirectionnelle cohérente.
     */
    public void setPetStore(PetStore petStore) {
        // Si on change d'animalerie, on se désinscrit proprement de l'ancienne
        if (this.petStore != null && this.petStore != petStore) {
            this.petStore.getAnimals().remove(this);
        }

        this.petStore = petStore;

        if (petStore != null) {
            petStore.getAnimals().add(this);
        }
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "{id=" + id + ", birth=" + birth + ", colour='" + colour + "'}";
    }
}
