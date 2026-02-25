package fr.epsi.petstore.domain;

import fr.epsi.petstore.domain.enums.FishLivEnv;
import fr.epsi.petstore.domain.enums.ProdType;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class BidirectionalRelationshipsTest {

    @Test
    void testAnimalPetStoreRelationship() {
        PetStore store1 = new PetStore("Store 1", "Manager 1");
        PetStore store2 = new PetStore("Store 2", "Manager 2");
        Cat cat = new Cat(LocalDate.of(2021, 3, 10), "noir", "CHIP-001");

        // Add animal to store1
        store1.addAnimal(cat);
        assertEquals(store1, cat.getPetStore());
        assertTrue(store1.getAnimals().contains(cat));

        // Change animal to store2 via setPetStore
        cat.setPetStore(store2);
        assertEquals(store2, cat.getPetStore());
        assertFalse(store1.getAnimals().contains(cat));
        assertTrue(store2.getAnimals().contains(cat));

        // Remove animal from store2
        store2.removeAnimal(cat);
        assertNull(cat.getPetStore());
        assertFalse(store2.getAnimals().contains(cat));
    }

    @Test
    void testProductPetStoreRelationship() {
        PetStore store = new PetStore("Store", "Manager");
        Product product = new Product("FOOD-001", "Food", ProdType.FOOD, 9.99);

        // Add product to store
        store.addProduct(product);
        assertTrue(store.getProducts().contains(product));
        assertTrue(product.getPetStores().contains(store));

        // Remove product from store
        store.removeProduct(product);
        assertFalse(store.getProducts().contains(product));
        assertFalse(product.getPetStores().contains(store));
    }

    @Test
    void testAddressPetStoreRelationship() {
        PetStore store = new PetStore("Store", "Manager");
        Address address = new Address("1", "Street", "12345", "City");

        // Set address on store
        store.setAddress(address);
        assertEquals(address, store.getAddress());
        assertEquals(store, address.getPetStore());
    }

    @Test
    void testMultipleAnimalsOnePetStore() {
        PetStore store = new PetStore("Store", "Manager");
        Cat cat1 = new Cat(LocalDate.of(2021, 3, 10), "noir", "CHIP-001");
        Cat cat2 = new Cat(LocalDate.of(2020, 11, 2), "blanc", "CHIP-002");
        Fish fish = new Fish(LocalDate.of(2023, 1, 5), "orange", FishLivEnv.FRESH_WATER);

        store.addAnimal(cat1);
        store.addAnimal(cat2);
        store.addAnimal(fish);

        assertEquals(3, store.getAnimals().size());
        assertEquals(store, cat1.getPetStore());
        assertEquals(store, cat2.getPetStore());
        assertEquals(store, fish.getPetStore());
    }

    @Test
    void testMultipleProductsMultiplePetStores() {
        PetStore store1 = new PetStore("Store 1", "Manager 1");
        PetStore store2 = new PetStore("Store 2", "Manager 2");
        Product product1 = new Product("FOOD-001", "Food", ProdType.FOOD, 9.99);
        Product product2 = new Product("ACC-001", "Accessory", ProdType.ACCESSORY, 14.99);

        // Store1 has both products
        store1.addProduct(product1);
        store1.addProduct(product2);

        // Store2 has only product1
        store2.addProduct(product1);

        assertEquals(2, store1.getProducts().size());
        assertEquals(1, store2.getProducts().size());
        assertEquals(2, product1.getPetStores().size());
        assertEquals(1, product2.getPetStores().size());

        assertTrue(product1.getPetStores().contains(store1));
        assertTrue(product1.getPetStores().contains(store2));
        assertTrue(product2.getPetStores().contains(store1));
        assertFalse(product2.getPetStores().contains(store2));
    }

    @Test
    void testAnimalChangeStoreTwice() {
        PetStore store1 = new PetStore("Store 1", "Manager 1");
        PetStore store2 = new PetStore("Store 2", "Manager 2");
        PetStore store3 = new PetStore("Store 3", "Manager 3");
        Cat cat = new Cat(LocalDate.of(2021, 3, 10), "noir", "CHIP-001");

        // Start with store1
        cat.setPetStore(store1);
        assertEquals(1, store1.getAnimals().size());
        assertEquals(0, store2.getAnimals().size());
        assertEquals(0, store3.getAnimals().size());

        // Move to store2
        cat.setPetStore(store2);
        assertEquals(0, store1.getAnimals().size());
        assertEquals(1, store2.getAnimals().size());
        assertEquals(0, store3.getAnimals().size());

        // Move to store3
        cat.setPetStore(store3);
        assertEquals(0, store1.getAnimals().size());
        assertEquals(0, store2.getAnimals().size());
        assertEquals(1, store3.getAnimals().size());
        assertEquals(store3, cat.getPetStore());
    }

    @Test
    void testRemoveProductFromMultipleStores() {
        PetStore store1 = new PetStore("Store 1", "Manager 1");
        PetStore store2 = new PetStore("Store 2", "Manager 2");
        Product product = new Product("FOOD-001", "Food", ProdType.FOOD, 9.99);

        store1.addProduct(product);
        store2.addProduct(product);

        assertEquals(2, product.getPetStores().size());

        // Remove from store1
        store1.removeProduct(product);
        assertEquals(1, product.getPetStores().size());
        assertTrue(product.getPetStores().contains(store2));
        assertFalse(product.getPetStores().contains(store1));

        // Remove from store2
        store2.removeProduct(product);
        assertEquals(0, product.getPetStores().size());
    }
}
