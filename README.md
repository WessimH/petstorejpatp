# TP Eval Java JPA / Hibernate (PetStore)

Ce dépôt implémente le TP “Animalerie” (EPSI B3 Dev) : mapping JPA + héritage JOINED + manipulations via `EntityManager`. fileciteturn0file0

## Auteurs
- **Wessim Harmel** (à compléter si vous êtes plusieurs)

## Architecture (multi-couches)

Objectif : isoler le **domaine** (entités JPA) du reste, et éviter le “tout dans le main”.

```
fr.epsi.petstore
├── app
│   └── Main.java                -> point d’entrée (bootstrap JPA + démo)
├── domain
│   ├── Address.java             -> entité adresse (1-1)
│   ├── PetStore.java            -> entité animalerie
│   ├── Product.java             -> entité produit (N-N)
│   ├── Animal.java              -> entité abstraite + héritage JOINED
│   ├── Cat.java                 -> sous-classe
│   ├── Fish.java                -> sous-classe
│   └── enums
│       ├── ProdType.java        -> enum
│       └── FishLivEnv.java      -> enum
├── repository
│   ├── PetStoreRepository.java  -> accès DB simple (find/save)
│   ├── ProductRepository.java   -> accès DB simple (save)
│   └── AnimalRepository.java    -> requêtes JPQL (animaux par animalerie)
└── service
    └── PetStoreService.java     -> logique “TP” (seed + requêtes)
```

### Relations JPA implémentées
- **PetStore 1-1 Address** (`@OneToOne`)
- **PetStore 1-N Animal** (`@OneToMany` / `@ManyToOne`)
- **PetStore N-N Product** (`@ManyToMany` + table de jointure)
- **Héritage** : `Animal` -> `Cat` / `Fish` avec stratégie **JOINED** (`@Inheritance(strategy = JOINED)`)

### Méthodes utilitaires (bidirectionnelles)
Les classes `PetStore`, `Animal` et `Product` contiennent des méthodes pour garder les relations cohérentes :
- `PetStore.addAnimal/removeAnimal`
- `PetStore.addProduct/removeProduct`
- `Animal.setPetStore` (gère l’ancienne relation si changement)
- `PetStore.setAddress` (rattache aussi l’adresse côté `Address`)

## Base de données & JPA

Le fichier `src/main/resources/META-INF/persistence.xml` contient une **persistence-unit** nommée `petstore`.

### Création du schéma
Hibernate est configuré pour créer le schéma automatiquement :
- `hibernate.hbm2ddl.auto = create-drop`

➡️ Donc au démarrage : création des tables, et à l’arrêt : suppression.

### Connexion MySQL (par défaut)
Dans `persistence.xml` :
- URL : `jdbc:mysql://localhost:3306/petstore?createDatabaseIfNotExist=true...`
- user : `root`
- password : `root`

Change ça selon ta machine.

## Lancer le projet

Pré-requis :
- Java 17+
- Maven
- MySQL qui tourne en local (ou adaptez `persistence.xml`)

### Démarrer la base de données avec Docker
```bash
docker-compose up -d
```

### Lancer l'application
```bash
mvn clean compile exec:java
```

### Lancer les tests
```bash
mvn test
```

Le projet inclut 50 tests unitaires et d'intégration couvrant :
- Les entités du domaine (Address, PetStore, Product, Animal, Cat, Fish)
- Les repositories (CRUD et requêtes JPQL)
- Le service (seedData et requêtes métier)
- Les relations bidirectionnelles

Voir [TEST_REPORT.md](TEST_REPORT.md) pour le détail complet des tests.

## Ce que fait le programme
Dans `PetStoreService.seedData()` :
- Insère **au moins 3 enregistrements** par table (produits, animaleries/adresses, chats, poissons)
- Crée les relations (N-N produits, 1-N animaux)
Puis :
- Exécute la requête JPQL : **tous les animaux d’une animalerie donnée** (ex: id=1)
# petstorejpatp
