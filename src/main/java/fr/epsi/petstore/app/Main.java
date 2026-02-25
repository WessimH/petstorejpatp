package fr.epsi.petstore.app;

import fr.epsi.petstore.service.PetStoreService;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

/**
 * Point d'entrée de l'application.
 * Lance la création du schéma (hibernate.hbm2ddl.auto) puis insère et requête des données.
 */
public class Main {

    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("petstore");
        EntityManager em = emf.createEntityManager();

        try {
            PetStoreService service = new PetStoreService(em);

            em.getTransaction().begin();
            service.seedData();
            em.getTransaction().commit();

            // Exemple : on requête les animaux de l'animalerie 1
            // (les ids sont auto-générés, mais vu qu'on insère dans cet ordre, l'id 1 est très probable)
            service.printAnimalsByPetStore(1L);

        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
            emf.close();
        }
    }
}
