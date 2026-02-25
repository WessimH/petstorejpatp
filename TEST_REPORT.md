# Rapport de Tests - PetStore JPA

> ⚠️ **Note**: Les tests de ce projet ont été générés par IA (GitHub Copilot).

## Vue d'ensemble
Tests unitaires et d'intégration complets pour le projet PetStore JPA.

## Résultats des tests
- **Total de tests**: 50
- **Réussis**: 50
- **Échoués**: 0
- **Ignorés**: 0
- **Statut**:  TOUS LES TESTS PASSENT

## Couverture des tests

### Tests de la couche Domaine (31 tests)

#### 1. AddressTest (3 tests)
-  testAddressCreation - Vérifie la création d'une entité Address
-  testAddressToString - Teste le formatage toString
-  testAddressSetters - Valide tous les setters

#### 2. ProductTest (3 tests)
-  testProductCreation - Vérifie la création d'un Product avec l'enum ProdType
-  testProductSetters - Valide tous les setters
-  testProductToString - Teste la représentation en chaîne de caractères

#### 3. CatTest (3 tests)
-  testCatCreation - Vérifie la création d'un Cat avec chipId
-  testCatSetters - Valide tous les setters
-  testCatToString - Teste le toString avec héritage

#### 4. FishTest (3 tests)
-  testFishCreation - Vérifie la création d'un Fish avec l'enum FishLivEnv
-  testFishSetters - Valide tous les setters
-  testFishToString - Teste le toString avec héritage

#### 5. PetStoreTest (12 tests)
-  testPetStoreCreation - Vérifie la création d'une entité PetStore
-  testSetAddress - Teste la relation 1-1 avec Address
-  testAddAnimal - Teste l'ajout d'animaux au magasin
-  testRemoveAnimal - Teste la suppression d'animaux du magasin
-  testAddProduct - Teste la relation N-N avec Product
-  testRemoveProduct - Teste la suppression de produits du magasin
-  testAddMultipleAnimals - Teste l'ajout de plusieurs animaux
-  testAddNullAnimal - Teste la sécurité contre les valeurs null (animaux)
-  testAddNullProduct - Teste la sécurité contre les valeurs null (produits)
-  testRemoveNullAnimal - Teste la suppression avec valeur null
-  testRemoveNullProduct - Teste la suppression avec valeur null
-  testSetters - Valide les setters de base

#### 6. BidirectionalRelationshipsTest (7 tests)
-  testAnimalPetStoreRelationship - Valide la synchronisation bidirectionnelle Animal-PetStore
-  testProductPetStoreRelationship - Valide la synchronisation bidirectionnelle Product-PetStore
-  testAddressPetStoreRelationship - Valide la synchronisation bidirectionnelle Address-PetStore
-  testMultipleAnimalsOnePetStore - Teste les relations 1-N
-  testMultipleProductsMultiplePetStores - Teste les relations M-N
-  testAnimalChangeStoreTwice - Teste le déplacement d'animaux entre magasins
-  testRemoveProductFromMultipleStores - Teste la suppression de produits de plusieurs magasins

### Tests de la couche Repository (11 tests)

#### 7. PetStoreRepositoryTest (4 tests)
-  testSaveAndFindById - Teste la persistence et la récupération
-  testFindByIdNotFound - Teste Optional.empty() pour les entités inexistantes
-  testSaveMultiplePetStores - Teste la persistence de plusieurs entités
-  testCascadeAddress - Teste CASCADE.ALL pour Address

#### 8. ProductRepositoryTest (2 tests)
-  testSaveProduct - Teste la persistence d'un Product
-  testSaveMultipleProducts - Teste plusieurs produits avec différents types

#### 9. AnimalRepositoryTest (5 tests)
-  testSaveCat - Teste la persistence de Cat avec héritage JOINED
-  testSaveFish - Teste la persistence de Fish avec héritage JOINED
-  testFindAllByPetStoreId - Teste la requête JPQL pour les animaux par magasin
-  testFindAllByPetStoreIdEmpty - Teste le résultat vide pour un magasin inexistant
-  testFindAllByPetStoreIdWithMultipleStores - Teste l'isolation des requêtes entre magasins

### Tests de la couche Service (8 tests)

#### 10. PetStoreServiceTest (8 tests)
-  testSeedData - Vérifie que seedData crée >= 3 enregistrements par table
-  testSeedDataRelationships - Valide toutes les relations après le seeding
-  testGetAnimalsByPetStore - Teste la méthode service pour récupérer les animaux
-  testGetAnimalsByPetStoreEmpty - Teste la gestion d'un résultat vide
-  testPrintAnimalsByPetStoreThrowsException - Teste l'exception pour un ID de magasin invalide
-  testPrintAnimalsByPetStore - Teste la méthode print avec des données valides
-  testSeedDataProductTypes - Vérifie que tous les ProdType enums sont utilisés
-  testSeedDataFishEnvironments - Vérifie que tous les FishLivEnv enums sont utilisés

## Fonctionnalités clés testées

### Fonctionnalités JPA
-  **Mapping d'entités** - Toutes les entités correctement mappées
-  **Relations 1-1** - PetStore ↔ Address (bidirectionnelle)
-  **Relations 1-N** - PetStore ↔ Animal (bidirectionnelle)
-  **Relations N-N** - PetStore ↔ Product (bidirectionnelle)
-  **Héritage** - Stratégie JOINED avec Animal → Cat/Fish
-  **Opérations en cascade** - CASCADE.ALL sur Address et Animals
-  **Suppression d'orphelins** - Testé avec suppression de relations
-  **Requêtes JPQL** - Requête findAllByPetStoreId validée

### Gestion des relations bidirectionnelles
-  **Méthodes utilitaires** - addAnimal, removeAnimal, addProduct, removeProduct
-  **Cohérence** - Les deux côtés des relations restent synchronisés
-  **Sécurité null** - Toutes les méthodes gèrent les entrées null
-  **Transitions d'état** - Déplacement d'entités entre parents fonctionne correctement

### Fonctionnalités de base de données
-  **H2 en mémoire** - Les tests utilisent H2 pour une exécution rapide et isolée
-  **Schéma automatique** - Hibernate crée le schéma automatiquement
-  **Contraintes uniques** - Unicité de code/chipId validée
-  **Mapping d'enums** - ProdType et FishLivEnv stockés en STRING

## Configuration des tests

### persistence.xml (test)
```xml
- Base de données : H2 en mémoire (jdbc:h2:mem:testdb)
- Schéma : create-drop (schéma frais par classe de test)
- Logs SQL : Désactivés pour une sortie propre
```

### Dépendances ajoutées
- JUnit 5 (5.10.2) - Framework de tests
- H2 Database (2.2.224) - Base de données en mémoire pour les tests
- Maven Surefire Plugin (3.2.5) - Exécution des tests

## Exécution des tests

```bash
# Lancer tous les tests
mvn test

# Lancer une classe de test spécifique
mvn test -Dtest=PetStoreServiceTest

# Lancer avec sortie détaillée
mvn test -X
```



