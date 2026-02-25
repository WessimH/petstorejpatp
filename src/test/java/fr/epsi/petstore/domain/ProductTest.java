package fr.epsi.petstore.domain;

import fr.epsi.petstore.domain.enums.ProdType;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProductTest {

    @Test
    void testProductCreation() {
        Product product = new Product("FOOD-001", "Croquettes premium", ProdType.FOOD, 19.99);

        assertEquals("FOOD-001", product.getCode());
        assertEquals("Croquettes premium", product.getLabel());
        assertEquals(ProdType.FOOD, product.getType());
        assertEquals(19.99, product.getPrice(), 0.001);
        assertNull(product.getId());
        assertNotNull(product.getPetStores());
        assertTrue(product.getPetStores().isEmpty());
    }

    @Test
    void testProductSetters() {
        Product product = new Product();
        product.setCode("ACC-001");
        product.setLabel("Laisse");
        product.setType(ProdType.ACCESSORY);
        product.setPrice(14.50);

        assertEquals("ACC-001", product.getCode());
        assertEquals("Laisse", product.getLabel());
        assertEquals(ProdType.ACCESSORY, product.getType());
        assertEquals(14.50, product.getPrice(), 0.001);
    }

    @Test
    void testProductToString() {
        Product product = new Product("FOOD-001", "Croquettes premium", ProdType.FOOD, 19.99);
        String str = product.toString();
        assertTrue(str.contains("FOOD-001"));
        assertTrue(str.contains("Croquettes premium"));
        assertTrue(str.contains("FOOD"));
        assertTrue(str.contains("19.99"));
    }
}
