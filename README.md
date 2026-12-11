# Gestionnaire de tâches

## 1. Présentation du projet

Ce projet consiste à développer un gestionnaire de tâches en Java. Il s'agit d'une application fonctionnant dans un terminal qui permet à un utilisateur d'organiser et de suivre ses tâches quotidiennes.

## 2. Objectifs

Les objectifs de ce projet sont :
- Mettre en pratique les bases de la programmation Java.
- Utiliser la programmation orientée objet.
- Manipuler des collections avec `ArrayList`.
- Gérer les interactions avec l'utilisateur à l'aide de `Scanner`.
- Découvrir l'utilisation de Git et GitHub pour suivre les différentes versions d'un projet informatique.

## 3. Fonctionnalités

L'application propose les fonctionnalités suivantes :

1. **Ajouter une tâche** : enregistrer une nouvelle tâche.
2. **Afficher les tâches** : consulter la liste des tâches enregistrées.
3. **Supprimer une tâche** : retirer une tâche de la liste.
4. **Terminer une tâche** : modifier son statut pour indiquer qu'elle est terminée.
5. **Rechercher une tâche** : retrouver une tâche à partir de son nom.
6. **Quitter** : fermer l'application.

L'application gère également les saisies incorrectes afin d'éviter les erreurs lors de l'utilisation du programme.

## 4. Technologies utilisées

- **Java 21** : langage de programmation.
- **ArrayList** : stockage des tâches.
- **Scanner** : lecture des saisies utilisateur.
- **Visual Studio Code** : environnement de développement.
- **Git** : gestion des versions du projet.
- **GitHub** : hébergement du dépôt et suivi des modifications.

## 5. Organisation des fichiers

- `Main.java` : contient le programme principal et le menu interactif.
- `Tache.java` : définit la classe Tache et ses attributs et méthodes.
- `.gitignore` : permet d'exclure les fichiers compilés `.class` du suivi Git.
- `README.md` : présente le projet et explique son fonctionnement.

## 6. Installation et exécution

### Prérequis

- Installer le JDK Java 21 ou une version compatible.
- Disposer d'un terminal ou de Visual Studio Code.

### Compilation

Depuis le dossier du projet, exécuter :

```bash
javac Main.java Tache.java
```

### Exécution

Lancer ensuite le programme avec :

```bash
java Main
```

## 7. Gestion du projet avec Git et GitHub

Le projet est suivi avec Git et hébergé sur GitHub.

Les modifications sont enregistrées progressivement à l'aide de commits afin de conserver un historique du développement.

Dépôt GitHub : https://github.com/augustinbayard-cmyk/GestionnaireTaches