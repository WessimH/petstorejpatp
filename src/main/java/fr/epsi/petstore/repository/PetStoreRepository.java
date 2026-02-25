package fr.epsi.petstore.repository;

import fr.epsi.petstore.domain.PetStore;
import jakarta.persistence.EntityManager;

import java.util.Optional;

/**
 * Accès aux données pour PetStore.
 * Ici c'est volontairement simple : on illustre la séparation en couches.
 */
public class PetStoreRepository {

    private final EntityManager em;

    public PetStoreRepository(EntityManager em) {
        this.em = em;
    }

    public void save(PetStore petStore) {
        em.persist(petStore);
    }

    public Optional<PetStore> findById(Long id) {
        return Optional.ofNullable(em.find(PetStore.class, id));
    }
}
