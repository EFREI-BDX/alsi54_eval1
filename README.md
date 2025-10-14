# Évaluation Java - Système de Bibliothèque

**Durée : 40 minutes**
**Barème : /20 points**

## Contexte

Vous devez compléter l'implémentation d'un système de gestion de bibliothèque simplifié. Le code contient des classes avec des méthodes à compléter (marquées par des TODO).

## Objectifs

Implémenter les méthodes manquantes dans les classes suivantes :
- **Livre** : représente un livre avec un système d'emprunt/retour
- **Emprunteur** : représente une personne qui emprunte des livres (maximum 3 livres)

## Structure du projet

```
src/
├── main/java/bibliotheque/
│   ├── Livre.java           # À compléter
│   └── Emprunteur.java      # À compléter
└── test/java/bibliotheque/
    ├── LivreTest.java       # Tests pour Livre (7 tests)
    └── EmprunteurTest.java  # Tests pour Emprunteur (10 tests)
```

## Concepts évalués

- **Encapsulation** : attributs privés, getters
- **Immutabilité** : utilisation de `final` pour les attributs constants
- **Structures de données** : ArrayList
- **Logique conditionnelle** : if/else, vérifications d'état
- **Méthodes** : constructeurs, getters, méthodes métier

## Instructions

### 1. Lire le code fourni

Examinez attentivement les classes `Livre.java` et `Emprunteur.java`. Les commentaires JavaDoc décrivent le comportement attendu de chaque méthode.

### 2. Compléter les méthodes TODO

Remplacez chaque commentaire `// TODO:` par l'implémentation appropriée.

#### Points importants :

**Classe Livre :**
- Un livre est disponible par défaut à la création
- La méthode `emprunter()` doit vérifier la disponibilité avant de marquer le livre comme non disponible
- Le format `toString()` doit être : `"Titre par Auteur (Année)"`

**Classe Emprunteur :**
- Maximum 3 livres empruntés simultanément (constante `MAX_EMPRUNTS`)
- Le nom complet doit être au format : `"Prénom Nom"`
- La méthode `getLivresEmpruntes()` doit retourner une **copie** de la liste (encapsulation)

### 3. Exécuter les tests

```bash
mvn test
```

Tous les tests doivent passer pour valider votre implémentation.

### 4. Vérifier votre travail

```bash
mvn clean test
```

Le résultat devrait afficher :
```
Tests run: 17, Failures: 0, Errors: 0, Skipped: 0
```

## Barème

| Critère | Points |
|---------|--------|
| **Classe Livre** | **10 points** |
| - Constructeur et getters (3 pts) | 3 |
| - Gestion de la disponibilité (3 pts) | 3 |
| - Méthode emprunter() (2 pts) | 2 |
| - Méthode toString() (2 pts) | 2 |
| **Classe Emprunteur** | **10 points** |
| - Constructeur et initialisation (2 pts) | 2 |
| - Gestion de la limite d'emprunts (3 pts) | 3 |
| - Ajout/retrait de livres (3 pts) | 3 |
| - Encapsulation de la liste (2 pts) | 2 |

## Conseils

1. **Lisez attentivement** les commentaires JavaDoc
2. **Testez régulièrement** : exécutez les tests après chaque méthode complétée
3. **Respectez les types de retour** indiqués dans les signatures de méthodes
4. **Attention à l'encapsulation** : n'exposez pas directement les collections internes
5. **Utilisez les attributs `final`** pour les données qui ne changent pas

## Commandes utiles

```bash
# Compiler le projet
mvn compile

# Exécuter tous les tests
mvn test

# Nettoyer et tester
mvn clean test

# Exécuter un test spécifique
mvn test -Dtest=LivreTest
mvn test -Dtest=EmprunteurTest
```

## Critères de réussite

✅ Tous les tests passent (17/17)
✅ Le code compile sans erreur
✅ Les principes d'encapsulation sont respectés
✅ Les attributs `final` sont utilisés correctement

Bon courage ! 🚀
