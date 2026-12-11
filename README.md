# Gestionnaire de tâches

## 1. Présentation du projet

Ce projet consiste à développer un gestionnaire de tâches en Java. Il s'agit d'une application fonctionnant dans un terminal qui permet à un utilisateur d'organiser et de suivre ses tâches quotidiennes.

## 2. Objectifs

- Mettre en pratique les bases de la programmation Java.
- Utiliser la programmation orientée objet.
- Manipuler des collections avec `ArrayList`.
- Gérer les interactions avec l'utilisateur à l'aide de `Scanner`.
- Découvrir Git et GitHub pour suivre les différentes versions d'un projet informatique.

## 3. Fonctionnalités

L'application propose les fonctionnalités suivantes :

1. **Ajouter une tâche** : enregistrer une nouvelle tâche.
2. **Afficher les tâches** : consulter la liste des tâches enregistrées.
3. **Supprimer une tâche** : retirer une tâche de la liste.
4. **Terminer une tâche** : modifier son statut pour indiquer qu'elle est terminée.
5. **Rechercher une tâche** : retrouver une tâche à partir de son nom.
6. **Quitter** : fermer l'application.

Le programme gère également les saisies incorrectes afin d'éviter les erreurs lors de son utilisation.

## 4. Technologies utilisées

- **Java 21** : langage de programmation.
- **JDK 21** : environnement de développement utiliser pour pour compiler et exécuter mon programme. Il fournit les commandes javac et java pour lancer le Main.
- **ArrayList** : stockage des tâches.
- **Scanner** : lecture des saisies utilisateur.
- **Visual Studio Code** : environnement de développement.
- **Git** : gestion des versions.
- **GitHub** : hébergement du dépôt et suivi des modifications.

## 5. Organisation des fichiers

```text
GestionnaireTaches/
├── src/
│   ├── Main.java
│   └── Tache.java
├── README.md
└── .gitignore
```

- `Main.java` : programme principal et menu interactif.
- `Tache.java` : classe représentant une tâche.
- `.gitignore` : exclusion des fichiers compilés `.class`.
- `README.md` : documentation du projet.

## 6. Installation et exécution

### Prérequis

- Installer le JDK Java 21 pour pouvoir compiler les fichiers sources ainsi que pour pouvoir exécuter le programme
- Disposer d'un terminal ou de Visual Studio Code.

### Récupération du projet

Cloner le dépôt GitHub :

```bash
git clone https://github.com/augustinbayard-cmyk/GestionnaireTaches.git
```

Se placer dans le dossier du projet :

```bash
cd GestionnaireTaches
```

### Compilation

Depuis la racine du projet, exécuter :

```bash
javac src/Main.java src/Tache.java
```

### Exécution

Lancer le programme avec :

```bash
java -cp src Main
```

## 7. Gestion du projet avec Git et GitHub

Le projet est suivi avec Git et hébergé sur GitHub.

Les modifications sont enregistrées progressivement à l'aide de commits afin de conserver un historique du développement.

Dépôt GitHub : https://github.com/augustinbayard-cmyk/GestionnaireTaches