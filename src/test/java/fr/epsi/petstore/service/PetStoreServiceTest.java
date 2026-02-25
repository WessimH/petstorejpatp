package fr.epsi.petstore.service;

import fr.epsi.petstore.domain.*;
import fr.epsi.petstore.domain.enums.FishLivEnv;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import org.junit.jupiter.api.*;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class PetStoreServiceTest {

    private EntityManagerFactory emf;
    private EntityManager em;
    private PetStoreService service;

    @BeforeEach
    void setUp() {
        emf = Persistence.createEntityManagerFactory("petstore-test");
        em = emf.createEntityManager();
        service = new PetStoreService(em);
    }

    @AfterEach
    void tearDown() {
        if (em != null) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            em.close();
        }
        if (emf != null) {
            emf.close();
        }
    }

    @Test
    void testSeedData() {
        em.getTransaction().begin();
        service.seedData();
        em.getTransaction().commit();

        // Verify products (at least 3)
        List<Product> products = em.createQuery("SELECT p FROM Product p", Product.class).getResultList();
        assertTrue(products.size() >= 3);

        // Verify pet stores (at least 3)
        List<PetStore> petStores = em.createQuery("SELECT ps FROM PetStore ps", PetStore.class).getResultList();
        assertTrue(petStores.size() >= 3);

        // Verify addresses (at least 3)
        List<Address> addresses = em.createQuery("SELECT a FROM Address a", Address.class).getResultList();
        assertTrue(addresses.size() >= 3);

        // Verify cats (at least 3)
        List<Cat> cats = em.createQuery("SELECT c FROM Cat c", Cat.class).getResultList();
        assertTrue(cats.size() >= 3);

        // Verify fish (at least 3)
        List<Fish> fish = em.createQuery("SELECT f FROM Fish f", Fish.class).getResultList();
        assertTrue(fish.size() >= 3);

        // Verify total animals
        List<Animal> animals = em.createQuery("SELECT a FROM Animal a", Animal.class).getResultList();
        assertTrue(animals.size() >= 6);
    }

    @Test
    void testSeedDataRelationships() {
        em.getTransaction().begin();
        service.seedData();
        em.getTransaction().commit();

        // Verify PetStore-Address relationship
        List<PetStore> petStores = em.createQuery("SELECT ps FROM PetStore ps", PetStore.class).getResultList();
        for (PetStore store : petStores) {
            assertNotNull(store.getAddress());
            assertEquals(store, store.getAddress().getPetStore());
        }

        // Verify PetStore-Product relationship (many-to-many)
        for (PetStore store : petStores) {
            assertFalse(store.getProducts().isEmpty());
        }

        // Verify PetStore-Animal relationship (one-to-many)
        for (PetStore store : petStores) {
            assertFalse(store.getAnimals().isEmpty());
            for (Animal animal : store.getAnimals()) {
                assertEquals(store, animal.getPetStore());
            }
        }
    }

    @Test
    void testGetAnimalsByPetStore() {
        em.getTransaction().begin();
        service.seedData();
        em.getTransaction().commit();

        // Get first pet store
        PetStore firstStore = em.createQuery("SELECT ps FROM PetStore ps ORDER BY ps.id", PetStore.class)
                .setMaxResults(1)
                .getSingleResult();

        List<Animal> animals = service.getAnimalsByPetStore(firstStore.getId());

        assertNotNull(animals);
        assertFalse(animals.isEmpty());

        // Verify all animals belong to the correct store
        for (Animal animal : animals) {
            assertEquals(firstStore.getId(), animal.getPetStore().getId());
        }
    }

    @Test
    void testGetAnimalsByPetStoreEmpty() {
        List<Animal> animals = service.getAnimalsByPetStore(999L);
        assertNotNull(animals);
        assertTrue(animals.isEmpty());
    }

    @Test
    void testPrintAnimalsByPetStoreThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.printAnimalsByPetStore(999L);
        });
    }

    @Test
    void testPrintAnimalsByPetStore() {
        em.getTransaction().begin();
        service.seedData();
        em.getTransaction().commit();

        PetStore firstStore = em.createQuery("SELECT ps FROM PetStore ps ORDER BY ps.id", PetStore.class)
                .setMaxResults(1)
                .getSingleResult();

        assertDoesNotThrow(() -> {
            service.printAnimalsByPetStore(firstStore.getId());
        });
    }

    @Test
    void testSeedDataProductTypes() {
        em.getTransaction().begin();
        service.seedData();
        em.getTransaction().commit();

        List<Product> products = em.createQuery("SELECT p FROM Product p", Product.class).getResultList();

        boolean hasFood = products.stream().anyMatch(p -> p.getType().toString().equals("FOOD"));
        boolean hasAccessory = products.stream().anyMatch(p -> p.getType().toString().equals("ACCESSORY"));
        boolean hasCleaning = products.stream().anyMatch(p -> p.getType().toString().equals("CLEANING"));

        assertTrue(hasFood);
        assertTrue(hasAccessory);
        assertTrue(hasCleaning);
    }

    @Test
    void testSeedDataFishEnvironments() {
        em.getTransaction().begin();
        service.seedData();
        em.getTransaction().commit();

        List<Fish> fish = em.createQuery("SELECT f FROM Fish f", Fish.class).getResultList();

        boolean hasFreshWater = fish.stream().anyMatch(f -> f.getLivingEnv() == FishLivEnv.FRESH_WATER);
        boolean hasSeaWater = fish.stream().anyMatch(f -> f.getLivingEnv() == FishLivEnv.SEA_WATER);

        assertTrue(hasFreshWater);
        assertTrue(hasSeaWater);
    }
}
