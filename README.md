
# Gestion des Expéditions – Design Patterns

Projet réalisé dans le cadre du module **Design Patterns** à l'ENSET Mohammedia.

L'objectif est de développer une application Java de gestion des expéditions en appliquant plusieurs patrons de conception afin d'obtenir une architecture modulaire, évolutive et maintenable.

## Présentation du projet

L'application permet de gérer le cycle de vie d'une expédition, de calculer son coût selon différentes politiques tarifaires, de suivre son état et de contrôler certaines opérations selon le rôle de l'utilisateur.

Une interface graphique JavaFX permet d'interagir avec les fonctionnalités principales.

## Technologies utilisées

- Java
- Maven
- JavaFX
- JUnit 5
- AspectJ
- PlantUML

## Design Patterns implémentés

| Pattern | Rôle dans le projet |
|---|---|
| Strategy | Gérer différentes politiques de calcul tarifaire |
| Adapter | Adapter l'ancien calculateur tarifaire à la nouvelle interface |
| Decorator | Ajouter des options tarifaires à une expédition |
| State | Gérer les différents états d'une expédition |
| Observer | Notifier les observateurs lors des changements d'état |
| Singleton | Centraliser le contexte de sécurité |
| Builder | Construire progressivement une expédition |
| Factory Method | Créer différentes politiques tarifaires |
| Facade | Simplifier l'accès aux fonctionnalités de gestion des expéditions |

## Architecture du projet

Le projet est organisé autour de plusieurs packages :

```text
src/
├── main/
│   ├── java/
│   │   └── net/
│   │       └── hajar/
│   │           └── logistique/
│   │               ├── modele/
│   │               ├── tarif/
│   │               ├── legacy/
│   │               ├── etat/
│   │               ├── observer/
│   │               ├── securite/
│   │               ├── builder/
│   │               ├── factory/
│   │               ├── facade/
│   │               └── app/
│   └── resources/
└── test/
    └── java/
```

## Fonctionnalités principales

- Création et gestion des expéditions.
- Calcul du coût avec différentes stratégies tarifaires.
- Adaptation d'un ancien système de calcul.
- Ajout d'options tarifaires avec le Decorator.
- Suivi du cycle de vie avec le pattern State.
- Notification des observateurs lors des changements d'état.
- Contrôle d'accès selon le rôle de l'utilisateur.
- Construction d'expéditions avec Builder.
- Création des politiques tarifaires avec Factory Method.
- Simplification des opérations avec Facade.
- Interface graphique développée avec JavaFX.

## Prérequis

Avant de lancer le projet, il faut disposer de :

- JDK 17 ou version compatible avec le projet.
- Maven.
- JavaFX configuré selon le `pom.xml`.

## Installation et exécution

### 1. Cloner le dépôt

```bash
git clone https://github.com/HajarBoulmane/Boulmane-Hajar-examen-designpatterns-enset.git
cd Boulmane-Hajar-examen-designpatterns-enset
```

### 2. Compiler le projet

```bash
mvn clean compile
```

### 3. Exécuter les tests

```bash
mvn test
```

### 4. Lancer l'application

```bash
mvn javafx:run
```

## Tests

Les tests unitaires sont réalisés avec **JUnit 5** afin de vérifier le comportement des différentes fonctionnalités et l'intégration des Design Patterns.

Pour lancer les tests :

```bash
mvn test
```

## Diagramme de classes

Le diagramme de classes UML du projet est disponible dans le dossier `screens/`.

## Captures d'écran

Les captures de l'implémentation et de l'exécution de l'application sont disponibles dans les dossiers `screens/` et `captures/`.

## Auteure

**Hajar Boulmane**

Étudiante en Génie du Logiciel et des Systèmes Informatiques Distribués (GLSID)  
ENSET Mohammedia – Université Hassan II de Casablanca

---

*Projet académique – Design Patterns*
