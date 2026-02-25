package fr.epsi.petstore.repository;

import fr.epsi.petstore.domain.Product;
import jakarta.persistence.EntityManager;

/**
 * Accès aux données pour Product.
 */
public class ProductRepository {

    private final EntityManager em;

    public ProductRepository(EntityManager em) {
        this.em = em;
    }

    public void save(Product product) {
        em.persist(product);
    }
}
