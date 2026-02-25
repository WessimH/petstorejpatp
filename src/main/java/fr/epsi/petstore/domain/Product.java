package fr.epsi.petstore.domain;

import fr.epsi.petstore.domain.enums.ProdType;
import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

/**
 * Produit vendu en animalerie.
 * Relation N-N avec PetStore.
 */
@Entity
@Table(name = "product")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String code;

    @Column(nullable = false)
    private String label;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ProdType type;

    private double price;

    @ManyToMany(mappedBy = "products")
    private Set<PetStore> petStores = new HashSet<>();

    public Product() {
        // Constructeur vide requis par JPA
    }

    public Product(String code, String label, ProdType type, double price) {
        this.code = code;
        this.label = label;
        this.type = type;
        this.price = price;
    }

    // --- Getters / Setters ---

    public Long getId() {
        return id;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public ProdType getType() {
        return type;
    }

    public void setType(ProdType type) {
        this.type = type;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public Set<PetStore> getPetStores() {
        return petStores;
    }

    @Override
    public String toString() {
        return "Product{id=" + id + ", code='" + code + "', label='" + label + "', type=" + type + ", price=" + price + "}";
    }
}
