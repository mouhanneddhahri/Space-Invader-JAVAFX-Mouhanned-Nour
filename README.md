# Space Invader JavaFX — Galactic Defenders (Design Patterns)

##  Description
Ce projet est un jeu JavaFX Space Invader.
L’objectif principal est de maîtriser les designs patterns avec les différents modèles et aussi appliquer le savoir-faire pour implémenter l’interface graphique de ce jeu.

Ce projet est réalisé dans un cadre universitaire.

---

##  Objectifs pédagogiques
- Appliquer correctement les Design Patterns
- Améliorer la lisibilité et la maintenabilité du code
- Séparer les responsabilités (logique, rendu, état, entrées clavier)
- Fournir un projet clair, structuré et exécutable

---

## Design Patterns utilisés

| Pattern | Rôle |
|------|------|
| Strategy | Gestion des différents types de tirs (Single / Double / Triple Shot) |
| Abstract Factory | Création des entités (Player, Enemy, Projectiles) |
| Command | Gestion des entrées clavier (LEFT, RIGHT, SPACE) |
| Composite | Gestion hiérarchique des entités du jeu |
| Iterator | Parcours des entités du Composite |
| State | Gestion des états du jeu (Menu, Playing, Pause, GameOver) |
| Singleton | GameEngine |

---

## Architecture du projet

src/main/java/com/galactic
├── core
│ └── GameEngine.java
├── view
│ └── Renderer.java
├── utils
│ └── Logger.java
├── patterns
│ ├── strategy
│ ├── command
│ ├── factory
│ ├── composite
│ └── state
├── GameApp.java
└── Launcher.java


---

## ▶️ Exécution du projet

### Prérequis
- Java 21
- JavaFX 21
- Maven

### Lancer le jeu
```bash
mvn javafx:run
Ou bien :

Ouvrir le projet dans IntelliJ IDEA

Exécuter la classe Launcher

 Contrôles du jeu 

 Flèche gauche : déplacer à gauche
 Flèche droite : déplacer à droite
 Espace : tirer
 ESC : pause
 ENTER : démarrer / recommencer


Auteur

Mouhanned Dhahri / Nour Ati
Projet JavaFX — Design Patterns
2025