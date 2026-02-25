package fr.epsi.petstore.repository;

import fr.epsi.petstore.domain.Product;
import fr.epsi.petstore.domain.enums.ProdType;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

class ProductRepositoryTest {

    private static EntityManagerFactory emf;
    private EntityManager em;
    private ProductRepository repository;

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
        repository = new ProductRepository(em);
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
    void testSaveProduct() {
        Product product = new Product("FOOD-001", "Test Food", ProdType.FOOD, 9.99);

        em.getTransaction().begin();
        repository.save(product);
        em.getTransaction().commit();

        assertNotNull(product.getId());

        Product found = em.find(Product.class, product.getId());
        assertNotNull(found);
        assertEquals("FOOD-001", found.getCode());
        assertEquals("Test Food", found.getLabel());
        assertEquals(ProdType.FOOD, found.getType());
        assertEquals(9.99, found.getPrice(), 0.001);
    }

    @Test
    void testSaveMultipleProducts() {
        Product p1 = new Product("FOOD-P001", "Food", ProdType.FOOD, 10.0);
        Product p2 = new Product("ACC-P001", "Accessory", ProdType.ACCESSORY, 15.0);
        Product p3 = new Product("CLE-P001", "Cleaning", ProdType.CLEANING, 5.0);

        em.getTransaction().begin();
        repository.save(p1);
        repository.save(p2);
        repository.save(p3);
        em.getTransaction().commit();

        assertNotNull(p1.getId());
        assertNotNull(p2.getId());
        assertNotNull(p3.getId());
    }
}
