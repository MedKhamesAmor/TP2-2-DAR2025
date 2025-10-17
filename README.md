# TP2 - Activité 2-2: Client-Serveur Calculator avec Objets Serializables

## Description
Implémentation d'un client et serveur en Java utilisant les sockets TCP pour échanger des objets serializables représentant des opérations mathématiques.

## Fonctionnalités
- Échange d'objets serializables entre client et serveur
- Classe Operation implémentant l'interface Serializable
- Support des opérations: +, -, *, /
- Validation des entrées côté client
- Gestion d'erreurs (division par zéro, format invalide)
- Calcul côté serveur et retour du résultat

## Structure du projet
src/
├── serverPackage/
│ └── Server.java
├── clientPackage/
│ └── Client.java
└── sharedPackage/
└── Operation.java

## Comment exécuter
1. Lancer Server.java en premier
2. Lancer Client.java ensuite
3. Entrer des opérations au format: `nombre opérateur nombre`
4. Exemples: `5 + 3`, `10 * 2`, `8 / 4`

## Technologies utilisées
- Java Sockets TCP
- Object Serialization
- ObjectInputStream / ObjectOutputStream

## Auteur
Med Khames Amor - LSI3 - Développement d'Applications Réparties
