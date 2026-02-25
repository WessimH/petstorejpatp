package fr.epsi.petstore.domain;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class CatTest {

    @Test
    void testCatCreation() {
        Cat cat = new Cat(LocalDate.of(2021, 3, 10), "noir", "CHIP-0001");

        assertEquals(LocalDate.of(2021, 3, 10), cat.getBirth());
        assertEquals("noir", cat.getColour());
        assertEquals("CHIP-0001", cat.getChipId());
        assertNull(cat.getId());
        assertNull(cat.getPetStore());
    }

    @Test
    void testCatSetters() {
        Cat cat = new Cat();
        cat.setBirth(LocalDate.of(2020, 5, 15));
        cat.setColour("blanc");
        cat.setChipId("CHIP-0002");

        assertEquals(LocalDate.of(2020, 5, 15), cat.getBirth());
        assertEquals("blanc", cat.getColour());
        assertEquals("CHIP-0002", cat.getChipId());
    }

    @Test
    void testCatToString() {
        Cat cat = new Cat(LocalDate.of(2021, 3, 10), "noir", "CHIP-0001");
        String str = cat.toString();
        assertTrue(str.contains("Cat"));
        assertTrue(str.contains("noir"));
        assertTrue(str.contains("CHIP-0001"));
    }
}
