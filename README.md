# Atelier Vehicule_DTO_Validator_Keywords

## Question 1

L'id est généré automatiquement par la base de données et le statut est mis par l'application (DISPONIBLE quand on crée un véhicule). Le client n'a pas besoin de les envoyer, donc ils ne sont pas dans VehiculeRequestDTO. Par contre on les met dans VehiculeResponseDTO parce que le client en a besoin pour savoir quel véhicule c'est et dans quel état il est.

## Question 2

Les équipements sont chargés en LAZY, c'est-à-dire seulement quand on les utilise, et ça marche seulement si la transaction est encore ouverte. Dans le contrôleur la transaction est déjà fermée, donc toDto donnerait une LazyInitializationException. En plus le contrôleur doit travailler avec des DTO et pas avec les entités.

## Question 3

Le DTO de requête correspond à ce que le client envoie, donc on vérifie les données dès qu'elles arrivent, avant le service, et on renvoie une erreur 400 claire. L'entité représente la table dans la base et elle est utilisée aussi ailleurs (par exemple le service remplit l'agence et le statut), donc mettre les contraintes dessus pourrait bloquer ces cas. Comme ça on garde aussi l'entité propre.
