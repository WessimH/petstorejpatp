package fr.epsi.petstore.repository;

import fr.epsi.petstore.domain.Address;
import fr.epsi.petstore.domain.PetStore;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import org.junit.jupiter.api.*;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class PetStoreRepositoryTest {

    private static EntityManagerFactory emf;
    private EntityManager em;
    private PetStoreRepository repository;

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
        repository = new PetStoreRepository(em);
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
    void testSaveAndFindById() {
        PetStore petStore = new PetStore("Test Pet Store", "Manager");
        petStore.setAddress(new Address("1", "Test Street", "12345", "TestCity"));

        em.getTransaction().begin();
        repository.save(petStore);
        em.getTransaction().commit();

        assertNotNull(petStore.getId());

        Optional<PetStore> found = repository.findById(petStore.getId());
        assertTrue(found.isPresent());
        assertEquals("Test Pet Store", found.get().getName());
        assertEquals("Manager", found.get().getManagerName());
        assertNotNull(found.get().getAddress());
        assertEquals("Test Street", found.get().getAddress().getStreet());
    }

    @Test
    void testFindByIdNotFound() {
        Optional<PetStore> found = repository.findById(999L);
        assertFalse(found.isPresent());
    }

    @Test
    void testSaveMultiplePetStores() {
        PetStore store1 = new PetStore("Store 1", "Manager 1");
        PetStore store2 = new PetStore("Store 2", "Manager 2");

        em.getTransaction().begin();
        repository.save(store1);
        repository.save(store2);
        em.getTransaction().commit();

        assertNotNull(store1.getId());
        assertNotNull(store2.getId());
        assertNotEquals(store1.getId(), store2.getId());
    }

    @Test
    void testCascadeAddress() {
        PetStore petStore = new PetStore("Cascade Test", "Manager");
        Address address = new Address("10", "Cascade St", "00000", "CascadeCity");
        petStore.setAddress(address);

        em.getTransaction().begin();
        repository.save(petStore);
        em.getTransaction().commit();

        em.clear();

        Optional<PetStore> found = repository.findById(petStore.getId());
        assertTrue(found.isPresent());
        assertNotNull(found.get().getAddress());
        assertEquals("Cascade St", found.get().getAddress().getStreet());
    }
}
