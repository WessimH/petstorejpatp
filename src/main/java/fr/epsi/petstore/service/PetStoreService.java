package fr.epsi.petstore.service;

import fr.epsi.petstore.domain.*;
import fr.epsi.petstore.domain.enums.FishLivEnv;
import fr.epsi.petstore.domain.enums.ProdType;
import fr.epsi.petstore.repository.AnimalRepository;
import fr.epsi.petstore.repository.PetStoreRepository;
import fr.epsi.petstore.repository.ProductRepository;
import jakarta.persistence.EntityManager;

import java.time.LocalDate;
import java.util.List;

/**
 * Cas d'usage "TP" :
 * - insérer au moins 3 enregistrements dans chaque table
 * - exécuter la requête "tous les animaux d'une animalerie"
 */
public class PetStoreService {

    private final EntityManager em;
    private final PetStoreRepository petStoreRepository;
    private final ProductRepository productRepository;
    private final AnimalRepository animalRepository;

    public PetStoreService(EntityManager em) {
        this.em = em;
        this.petStoreRepository = new PetStoreRepository(em);
        this.productRepository = new ProductRepository(em);
        this.animalRepository = new AnimalRepository(em);
    }

    public void seedData() {
        // --- Produits (au moins 3) ---
        Product croquettes = new Product("FOOD-001", "Croquettes premium", ProdType.FOOD, 19.99);
        Product laisse = new Product("ACC-001", "Laisse anti-fugue", ProdType.ACCESSORY, 14.50);
        Product shampoing = new Product("CLE-001", "Shampoing doux", ProdType.CLEANING, 9.90);

        productRepository.save(croquettes);
        productRepository.save(laisse);
        productRepository.save(shampoing);

        // --- Animaleries (au moins 3) + Adresses (au moins 3) ---
        PetStore store1 = new PetStore("Nantes Pet", "Mina");
        store1.setAddress(new Address("12", "Rue du Chat", "44000", "Nantes"));

        PetStore store2 = new PetStore("Tunis Pet", "Sami");
        store2.setAddress(new Address("5B", "Avenue des Poissons", "1002", "Tunis"));

        PetStore store3 = new PetStore("Sorrento Pet", "Giulia");
        store3.setAddress(new Address("77", "Via Marina", "80067", "Sorrento"));

        // Relations N-N : on répartit les produits sur les animaleries
        store1.addProduct(croquettes);
        store1.addProduct(laisse);

        store2.addProduct(croquettes);
        store2.addProduct(shampoing);

        store3.addProduct(laisse);
        store3.addProduct(shampoing);

        petStoreRepository.save(store1);
        petStoreRepository.save(store2);
        petStoreRepository.save(store3);

        // --- Animaux : pour remplir animal + cat + fish ---
        // On crée 3 chats et 3 poissons (comme ça les tables "cat" et "fish" ont chacune >= 3 lignes).
        Cat c1 = new Cat(LocalDate.of(2021, 3, 10), "noir", "CHIP-0001");
        Cat c2 = new Cat(LocalDate.of(2020, 11, 2), "blanc", "CHIP-0002");
        Cat c3 = new Cat(LocalDate.of(2019, 6, 25), "tigré", "CHIP-0003");

        Fish f1 = new Fish(LocalDate.of(2023, 1, 5), "orange", FishLivEnv.FRESH_WATER);
        Fish f2 = new Fish(LocalDate.of(2022, 8, 19), "bleu", FishLivEnv.SEA_WATER);
        Fish f3 = new Fish(LocalDate.of(2024, 2, 14), "rouge", FishLivEnv.FRESH_WATER);

        // Affectations (relation 1-N) via méthode utilitaire
        store1.addAnimal(c1);
        store1.addAnimal(f1);

        store2.addAnimal(c2);
        store2.addAnimal(f2);

        store3.addAnimal(c3);
        store3.addAnimal(f3);

        // Persist des animaux : storeX est déjà persist (cascade sur animals),
        // mais on persiste explicitement aussi, pour que ce soit clair.
        animalRepository.save(c1);
        animalRepository.save(c2);
        animalRepository.save(c3);
        animalRepository.save(f1);
        animalRepository.save(f2);
        animalRepository.save(f3);
    }

    public List<Animal> getAnimalsByPetStore(Long petStoreId) {
        return animalRepository.findAllByPetStoreId(petStoreId);
    }

    public void printAnimalsByPetStore(Long petStoreId) {
        PetStore store = petStoreRepository.findById(petStoreId)
                .orElseThrow(() -> new IllegalArgumentException("Animalerie introuvable : id=" + petStoreId));

        System.out.println("\n=== Animaux de l'animalerie : " + store.getName() + " (id=" + store.getId() + ") ===");
        List<Animal> animals = getAnimalsByPetStore(petStoreId);
        animals.forEach(a -> System.out.println(" - " + a + " | store=" + a.getPetStore().getName()));
    }
}
