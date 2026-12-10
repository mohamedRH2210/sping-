# AutoLoc API

API REST Spring Boot pour une agence de location de véhicules : agences, véhicules, équipements, clients, employés, réservations, contrats, paiements et maintenance.

Projet réalisé en binôme dans le cadre des ateliers Spring Boot à ESPRIT (4SSA16, 2026/2027).

## Fonctionnalités

- Architecture en couches : repositories Spring Data JPA, services, contrôleurs REST
- DTO de requête et de réponse, mapping avec MapStruct
- Validation des entrées avec Bean Validation et erreurs 400 claires
- Gestionnaire global d'exceptions (`ResourceNotFoundException`, `BusinessRuleException`)
- Relations JPA OneToMany, ManyToMany et OneToOne, avec cascade et `orphanRemoval`
- Documentation Swagger / OpenAPI
- Tests unitaires du service véhicules et tests d'intégration Swagger / DTO

## Stack

Java 17 · Spring Boot 4 · Spring Data JPA · MySQL · MapStruct · Lombok · springdoc-openapi · JUnit

## Lancer le projet

Prérequis : JDK 17, MySQL en local.

```bash
export DB_USERNAME=root
export DB_PASSWORD=ton_mot_de_passe
./mvnw spring-boot:run
```

L'API écoute sur `http://localhost:8082/api` et Swagger UI sur `http://localhost:8082/api/swagger-ui/index.html`.

## Réponses de l'atelier DTO, Validator et Keywords


### Question 1

L'id est généré automatiquement par la base de données et le statut est mis par l'application (DISPONIBLE quand on crée un véhicule). Le client n'a pas besoin de les envoyer, donc ils ne sont pas dans VehiculeRequestDTO. Par contre on les met dans VehiculeResponseDTO parce que le client en a besoin pour savoir quel véhicule c'est et dans quel état il est.

### Question 2

Les équipements sont chargés en LAZY, c'est-à-dire seulement quand on les utilise, et ça marche seulement si la transaction est encore ouverte. Dans le contrôleur la transaction est déjà fermée, donc toDto donnerait une LazyInitializationException. En plus le contrôleur doit travailler avec des DTO et pas avec les entités.

### Question 3

Le DTO de requête correspond à ce que le client envoie, donc on vérifie les données dès qu'elles arrivent, avant le service, et on renvoie une erreur 400 claire. L'entité représente la table dans la base et elle est utilisée aussi ailleurs (par exemple le service remplit l'agence et le statut), donc mettre les contraintes dessus pourrait bloquer ces cas. Comme ça on garde aussi l'entité propre.
