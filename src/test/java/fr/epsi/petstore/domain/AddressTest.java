package fr.epsi.petstore.domain;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class AddressTest {

    @Test
    void testAddressCreation() {
        Address address = new Address("12", "Rue du Chat", "44000", "Nantes");

        assertEquals("12", address.getNumber());
        assertEquals("Rue du Chat", address.getStreet());
        assertEquals("44000", address.getZipCode());
        assertEquals("Nantes", address.getCity());
        assertNull(address.getId());
        assertNull(address.getPetStore());
    }

    @Test
    void testAddressToString() {
        Address address = new Address("12", "Rue du Chat", "44000", "Nantes");
        assertEquals("12 Rue du Chat, 44000 Nantes", address.toString());
    }

    @Test
    void testAddressSetters() {
        Address address = new Address();
        address.setNumber("5");
        address.setStreet("Avenue Test");
        address.setZipCode("75001");
        address.setCity("Paris");

        assertEquals("5", address.getNumber());
        assertEquals("Avenue Test", address.getStreet());
        assertEquals("75001", address.getZipCode());
        assertEquals("Paris", address.getCity());
    }
}
