package fr.epsi.petstore.repository;

import fr.epsi.petstore.domain.*;
import fr.epsi.petstore.domain.enums.FishLivEnv;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import org.junit.jupiter.api.*;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class AnimalRepositoryTest {

    private static EntityManagerFactory emf;
    private EntityManager em;
    private AnimalRepository animalRepository;
    private PetStoreRepository petStoreRepository;

    @BeforeAll
    static void setUpAll() {
        emf = Persistence.createEntityManagerFactory("petstore-test");
    }

    @AfterAll
    static void tearDownAll() {
        if (emf != null) {
            emf.close();
        }
    }

    @BeforeEach
    void setUp() {
        em = emf.createEntityManager();
        animalRepository = new AnimalRepository(em);
        petStoreRepository = new PetStoreRepository(em);
    }

    @AfterEach
    void tearDown() {
        if (em != null) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            em.close();
        }
    }

    @Test
    void testSaveCat() {
        Cat cat = new Cat(LocalDate.of(2021, 3, 10), "noir", "CHIP-CAT001");

        em.getTransaction().begin();
        animalRepository.save(cat);
        em.getTransaction().commit();

        assertNotNull(cat.getId());

        Animal found = em.find(Animal.class, cat.getId());
        assertNotNull(found);
        assertTrue(found instanceof Cat);
        assertEquals("CHIP-CAT001", ((Cat) found).getChipId());
    }

    @Test
    void testSaveFish() {
        Fish fish = new Fish(LocalDate.of(2023, 1, 5), "orange", FishLivEnv.FRESH_WATER);

        em.getTransaction().begin();
        animalRepository.save(fish);
        em.getTransaction().commit();

        assertNotNull(fish.getId());

        Animal found = em.find(Animal.class, fish.getId());
        assertNotNull(found);
        assertTrue(found instanceof Fish);
        assertEquals(FishLivEnv.FRESH_WATER, ((Fish) found).getLivingEnv());
    }

    @Test
    void testFindAllByPetStoreId() {
        PetStore store = new PetStore("Test Store", "Manager");
        Cat cat1 = new Cat(LocalDate.of(2021, 3, 10), "noir", "CHIP-001");
        Cat cat2 = new Cat(LocalDate.of(2020, 11, 2), "blanc", "CHIP-002");
        Fish fish = new Fish(LocalDate.of(2023, 1, 5), "orange", FishLivEnv.FRESH_WATER);

        store.addAnimal(cat1);
        store.addAnimal(cat2);
        store.addAnimal(fish);

        em.getTransaction().begin();
        petStoreRepository.save(store);
        animalRepository.save(cat1);
        animalRepository.save(cat2);
        animalRepository.save(fish);
        em.getTransaction().commit();

        List<Animal> animals = animalRepository.findAllByPetStoreId(store.getId());

        assertNotNull(animals);
        assertEquals(3, animals.size());
        assertTrue(animals.stream().anyMatch(a -> a instanceof Cat && ((Cat) a).getChipId().equals("CHIP-001")));
        assertTrue(animals.stream().anyMatch(a -> a instanceof Cat && ((Cat) a).getChipId().equals("CHIP-002")));
        assertTrue(animals.stream().anyMatch(a -> a instanceof Fish));
    }

    @Test
    void testFindAllByPetStoreIdEmpty() {
        List<Animal> animals = animalRepository.findAllByPetStoreId(999L);
        assertNotNull(animals);
        assertTrue(animals.isEmpty());
    }

    @Test
    void testFindAllByPetStoreIdWithMultipleStores() {
        PetStore store1 = new PetStore("Store 1", "Manager 1");
        PetStore store2 = new PetStore("Store 2", "Manager 2");

        Cat cat1 = new Cat(LocalDate.of(2021, 3, 10), "noir", "CHIP-A001");
        Cat cat2 = new Cat(LocalDate.of(2020, 11, 2), "blanc", "CHIP-A002");

        store1.addAnimal(cat1);
        store2.addAnimal(cat2);

        em.getTransaction().begin();
        petStoreRepository.save(store1);
        petStoreRepository.save(store2);
        animalRepository.save(cat1);
        animalRepository.save(cat2);
        em.getTransaction().commit();

        List<Animal> store1Animals = animalRepository.findAllByPetStoreId(store1.getId());
        List<Animal> store2Animals = animalRepository.findAllByPetStoreId(store2.getId());

        assertEquals(1, store1Animals.size());
        assertEquals(1, store2Animals.size());
        assertEquals("CHIP-A001", ((Cat) store1Animals.get(0)).getChipId());
        assertEquals("CHIP-A002", ((Cat) store2Animals.get(0)).getChipId());
    }
}
