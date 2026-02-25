package fr.epsi.petstore.domain;

import fr.epsi.petstore.domain.enums.FishLivEnv;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class FishTest {

    @Test
    void testFishCreation() {
        Fish fish = new Fish(LocalDate.of(2023, 1, 5), "orange", FishLivEnv.FRESH_WATER);

        assertEquals(LocalDate.of(2023, 1, 5), fish.getBirth());
        assertEquals("orange", fish.getColour());
        assertEquals(FishLivEnv.FRESH_WATER, fish.getLivingEnv());
        assertNull(fish.getId());
        assertNull(fish.getPetStore());
    }

    @Test
    void testFishSetters() {
        Fish fish = new Fish();
        fish.setBirth(LocalDate.of(2022, 8, 19));
        fish.setColour("bleu");
        fish.setLivingEnv(FishLivEnv.SEA_WATER);

        assertEquals(LocalDate.of(2022, 8, 19), fish.getBirth());
        assertEquals("bleu", fish.getColour());
        assertEquals(FishLivEnv.SEA_WATER, fish.getLivingEnv());
    }

    @Test
    void testFishToString() {
        Fish fish = new Fish(LocalDate.of(2023, 1, 5), "orange", FishLivEnv.FRESH_WATER);
        String str = fish.toString();
        assertTrue(str.contains("Fish"));
        assertTrue(str.contains("orange"));
        assertTrue(str.contains("FRESH_WATER"));
    }
}
