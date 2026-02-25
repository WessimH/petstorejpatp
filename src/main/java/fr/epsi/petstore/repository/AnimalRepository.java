package fr.epsi.petstore.repository;

import fr.epsi.petstore.domain.Animal;
import jakarta.persistence.EntityManager;

import java.util.List;

/**
 * Accès aux données pour Animal.
 */
public class AnimalRepository {

    private final EntityManager em;

    public AnimalRepository(EntityManager em) {
        this.em = em;
    }

    public void save(Animal animal) {
        em.persist(animal);
    }

    /**
     * Requête demandée : récupérer tous les animaux d'une animalerie.
     */
    public List<Animal> findAllByPetStoreId(Long petStoreId) {
        return em.createQuery(
                        "SELECT a FROM Animal a WHERE a.petStore.id = :id ORDER BY a.id",
                        Animal.class
                )
                .setParameter("id", petStoreId)
                .getResultList();
    }
}
