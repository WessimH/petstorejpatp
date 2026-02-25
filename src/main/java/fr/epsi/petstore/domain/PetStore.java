package fr.epsi.petstore.domain;

import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

/**
 * Animalerie.
 * - 1-1 : Address
 * - 1-N : Animal
 * - N-N : Product
 */
@Entity
@Table(name = "pet_store")
public class PetStore {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    private String managerName;

    @OneToOne(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "address_id", unique = true)
    private Address address;

    @OneToMany(mappedBy = "petStore", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<Animal> animals = new HashSet<>();

    @ManyToMany
    @JoinTable(
            name = "pet_store_product",
            joinColumns = @JoinColumn(name = "pet_store_id"),
            inverseJoinColumns = @JoinColumn(name = "product_id")
    )
    private Set<Product> products = new HashSet<>();

    public PetStore() {
        // Constructeur vide requis par JPA
    }

    public PetStore(String name, String managerName) {
        this.name = name;
        this.managerName = managerName;
    }

    // --- Méthodes utilitaires (bidirectionnelles) ---

    public void setAddress(Address address) {
        this.address = address;
        if (address != null) {
            address.setPetStore(this);
        }
    }

    public void addAnimal(Animal animal) {
        if (animal == null) return;
        animals.add(animal);
        animal.setPetStore(this);
    }

    public void removeAnimal(Animal animal) {
        if (animal == null) return;
        animals.remove(animal);
        animal.setPetStore(null);
    }

    public void addProduct(Product product) {
        if (product == null) return;
        products.add(product);
        product.getPetStores().add(this);
    }

    public void removeProduct(Product product) {
        if (product == null) return;
        products.remove(product);
        product.getPetStores().remove(this);
    }

    // --- Getters / Setters ---

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getManagerName() {
        return managerName;
    }

    public void setManagerName(String managerName) {
        this.managerName = managerName;
    }

    public Address getAddress() {
        return address;
    }

    public Set<Animal> getAnimals() {
        return animals;
    }

    public Set<Product> getProducts() {
        return products;
    }

    @Override
    public String toString() {
        return "PetStore{id=" + id + ", name='" + name + "', managerName='" + managerName + "', address=" + address + "}";
    }
}
