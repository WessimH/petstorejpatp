package fr.epsi.petstore.domain;

import fr.epsi.petstore.domain.enums.FishLivEnv;
import fr.epsi.petstore.domain.enums.ProdType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class PetStoreTest {

    private PetStore petStore;
    private Address address;
    private Cat cat;
    private Fish fish;
    private Product product;

    @BeforeEach
    void setUp() {
        petStore = new PetStore("Nantes Pet", "Mina");
        address = new Address("12", "Rue du Chat", "44000", "Nantes");
        cat = new Cat(LocalDate.of(2021, 3, 10), "noir", "CHIP-0001");
        fish = new Fish(LocalDate.of(2023, 1, 5), "orange", FishLivEnv.FRESH_WATER);
        product = new Product("FOOD-001", "Croquettes premium", ProdType.FOOD, 19.99);
    }

    @Test
    void testPetStoreCreation() {
        assertEquals("Nantes Pet", petStore.getName());
        assertEquals("Mina", petStore.getManagerName());
        assertNull(petStore.getId());
        assertNull(petStore.getAddress());
        assertNotNull(petStore.getAnimals());
        assertTrue(petStore.getAnimals().isEmpty());
        assertNotNull(petStore.getProducts());
        assertTrue(petStore.getProducts().isEmpty());
    }

    @Test
    void testSetAddress() {
        petStore.setAddress(address);

        assertEquals(address, petStore.getAddress());
        assertEquals(petStore, address.getPetStore());
    }

    @Test
    void testAddAnimal() {
        petStore.addAnimal(cat);

        assertTrue(petStore.getAnimals().contains(cat));
        assertEquals(petStore, cat.getPetStore());
    }

    @Test
    void testRemoveAnimal() {
        petStore.addAnimal(cat);
        petStore.removeAnimal(cat);

        assertFalse(petStore.getAnimals().contains(cat));
        assertNull(cat.getPetStore());
    }

    @Test
    void testAddProduct() {
        petStore.addProduct(product);

        assertTrue(petStore.getProducts().contains(product));
        assertTrue(product.getPetStores().contains(petStore));
    }

    @Test
    void testRemoveProduct() {
        petStore.addProduct(product);
        petStore.removeProduct(product);

        assertFalse(petStore.getProducts().contains(product));
        assertFalse(product.getPetStores().contains(petStore));
    }

    @Test
    void testAddMultipleAnimals() {
        petStore.addAnimal(cat);
        petStore.addAnimal(fish);

        assertEquals(2, petStore.getAnimals().size());
        assertTrue(petStore.getAnimals().contains(cat));
        assertTrue(petStore.getAnimals().contains(fish));
    }

    @Test
    void testAddNullAnimal() {
        petStore.addAnimal(null);
        assertTrue(petStore.getAnimals().isEmpty());
    }

    @Test
    void testAddNullProduct() {
        petStore.addProduct(null);
        assertTrue(petStore.getProducts().isEmpty());
    }

    @Test
    void testRemoveNullAnimal() {
        petStore.removeAnimal(null);
        assertTrue(petStore.getAnimals().isEmpty());
    }

    @Test
    void testRemoveNullProduct() {
        petStore.removeProduct(null);
        assertTrue(petStore.getProducts().isEmpty());
    }

    @Test
    void testSetters() {
        petStore.setName("New Name");
        petStore.setManagerName("New Manager");

        assertEquals("New Name", petStore.getName());
        assertEquals("New Manager", petStore.getManagerName());
    }
}
