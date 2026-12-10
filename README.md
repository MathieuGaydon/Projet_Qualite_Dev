# Projet – Qualité de développement

## 1. Présentation

Ce projet a été réalisé dans le cadre du cours **Qualité de développement** de l'IUT d'Aix-Marseille Université.

Il consiste en une application Java en ligne de commande permettant de simuler deux univers :

- **Le village du Père Noël** : gestion des bâtiments, des personnages, de leurs activités, de leurs besoins et de la magie de Noël.
- **La colonie de lycanthropes** : gestion des individus, des meutes, de leur hiérarchie sociale, de la reproduction et des interactions entre lycanthropes.

L'application propose des simulations interactives dans le terminal, avec des actions réalisées par l'utilisateur et des événements automatiques.

### Auteurs

- Chardonnet Kyle
- Gaydon Mathieu
- Liu Wanfu

---

## 2. Fonctionnalités

### Village du Père Noël

- Création et gestion des bâtiments avec des contraintes de superficie et de capacité d'accueil.
- Gestion de différents personnages : lutins, fées, enfants, rennes, bonshommes de neige et autres créatures.
- Gestion des caractéristiques des personnages : âge, faim, repos et magie.
- Gestion des stocks de nourriture et de la propreté des bâtiments.
- Déroulement d'une simulation par intervalles de temps, avec événements aléatoires.
- Intervention du Père Noël pour examiner et entretenir les bâtiments ou déplacer des personnages.
- Calcul de la magie totale du village et détermination des conditions de victoire ou de défaite.

### Colonie de lycanthropes

- Gestion d'une colonie composée de meutes et d'individus solitaires.
- Organisation hiérarchique des meutes selon les rangs de dominance, de l'Alpha à l'Oméga.
- Formation d'un couple Alpha et gestion de la reproduction.
- Évolution des rangs et gestion des relations de dominance.
- Hurlements et interactions entre les lycanthropes.
- Vieillissement et transformation de certains lycanthropes en humains.
- Création automatique de meutes selon le déroulement des cycles.

---

## 3. Prérequis

- **Java 21** ou version ultérieure compatible.
- Un environnement de développement Java (IntelliJ IDEA recommandé, mais non obligatoire).
- Un terminal permettant l'exécution d'une application en ligne de commande.

Aucune bibliothèque externe n'est nécessaire pour les fonctionnalités présentes dans le code fourni.

---

## 4. Compilation et lancement

### Avec IntelliJ IDEA

1. Ouvrir le dossier `Projet_Qualite_Dev` dans IntelliJ IDEA.
2. Vérifier que le SDK du projet est configuré sur Java 21.
3. Ouvrir le fichier `village/Simulation.java`.
4. Exécuter la méthode `main` de la classe `village.Simulation`.
5. Interagir avec l'application directement dans la console.

### Depuis un terminal

Depuis la racine du projet, compiler les sources :

```bash
mkdir out
javac --release 21 -d out $(find buildings characters enums village -name "*.java")
```

Puis lancer la simulation :

```bash
java -cp out village.Simulation
```

---

## 5. Structure du projet

```text
Projet_Qualite_Dev/
│
├── buildings/
│   ├── Building.java
│   ├── CandyStore.java
│   ├── ClockTower.java
│   ├── DormitoryChalet.java
│   ├── Enclosure.java
│   ├── MagicSchool.java
│   ├── Playground.java
│   ├── PostOffice.java
│   ├── SantaHouse.java
│   ├── Storage.java
│   ├── ToyShop.java
│   └── Workshop.java
│
├── characters/
│   ├── Character.java
│   │
│   ├── creatures/
│   │   ├── Creature.java
│   │   ├── LivingSnowman.java
│   │   ├── Lycanthrope.java
│   │   ├── NorthernSpirit.java
│   │   ├── Reindeer.java
│   │   │
│   │   └── lycanthropes/
│   │       ├── AlphaCouple.java
│   │       ├── Howl.java
│   │       ├── Lycanthrope.java
│   │       ├── LycanthropeColony.java
│   │       └── Pack.java
│   │
│   ├── humanoids/
│   │   ├── ChristmasFairy.java
│   │   ├── Elf.java
│   │   ├── Humanoid.java
│   │   ├── PostalElf.java
│   │   └── VisitorChild.java
│   │
│   └── interfaces/
│       ├── Entertainable.java
│       ├── FantasticalBeing.java
│       └── Workable.java
│
├── enums/
│   ├── AgeCategory.java
│   ├── CleanlinessLevel.java
│   ├── DominanceRank.java
│   ├── Food.java
│   ├── Gender.java
│   └── HowlType.java
│
├── village/
│   ├── SantaClaus.java
│   ├── Simulation.java
│   └── Village.java
│
├── .gitignore
├── README.md
└── historiquePrompts.md
```

### Description des paquetages

- **buildings** : contient les classes représentant les bâtiments du village, leurs caractéristiques, leur capacité d'accueil et leurs activités.
- **characters** : contient la classe abstraite commune à tous les personnages.
- **characters.creatures** : regroupe les créatures du village, notamment les rennes, les esprits du Nord et les bonshommes de neige.
- **characters.creatures.lycanthropes** : regroupe les classes dédiées à la gestion des lycanthropes, des meutes, des couples Alpha, des hurlements et de la colonie.
- **characters.humanoids** : contient les différentes catégories de personnages humanoïdes, notamment les lutins, les fées et les enfants.
- **characters.interfaces** : définit les interfaces décrivant certains comportements des personnages.
- **enums** : regroupe les énumérations utilisées pour représenter les catégories d'âge, les rangs hiérarchiques, les genres, la nourriture et les niveaux de propreté.
- **village** : contient la logique générale du village, la gestion du Père Noël et le point d'entrée de la simulation.

---

## 6. Concepts Java utilisés

Le projet met en œuvre plusieurs concepts de programmation orientée objet et de Java.

| Concept | Utilisation dans le projet |
|---|---|
| Classes abstraites | `Character`, `Building`, `Creature` et `Humanoid` définissent des bases communes. |
| Héritage | Les classes `Elf`, `Reindeer`, `LivingSnowman` et les différents bâtiments héritent de classes parentes. |
| Interfaces | `Workable`, `Entertainable` et `FantasticalBeing` définissent des comportements partagés. |
| Généricité | Utilisation de collections paramétrées telles que `List<Character>` et `Set<Lycanthrope>`. |
| Énumérations | `Gender`, `Food`, `AgeCategory`, `DominanceRank`, `HowlType` et `CleanlinessLevel`. |
| Collections | Utilisation de `ArrayList`, `HashSet`, `EnumMap` et des interfaces `List`, `Set` et `Map`. |
| Itérateurs | Parcours et modification de la collection des lycanthropes solitaires dans `LycanthropeColony`. |
| Exceptions | Utilisation de `IllegalArgumentException` pour contrôler certaines opérations invalides dans `Pack` et `LycanthropeColony`. |
| Modèle de conception Singleton | La classe `SantaClaus` garantit l'utilisation d'une instance unique du Père Noël. |
| Algorithme de tri | Un tri par sélection est utilisé dans `LycanthropeColony` pour organiser les lycanthropes selon leur niveau. |
| Pattern matching | Utilisation de `instanceof` avec déclaration de variable, notamment dans `Village`. |
| Gestion des ressources | Utilisation de `try-with-resources` pour la fermeture du `Scanner` dans `Simulation`. |

---

## 7. Limites connues et améliorations possibles

Plusieurs aspects du projet pourraient être approfondis :

- **Simulation temporelle** : les simulations reposent sur des cycles et des intervalles prédéfinis. La gestion du temps et la synchronisation des différents univers restent perfectibles.
- **Intégration des simulations** : la gestion du village et celle de la colonie de lycanthropes sont organisées dans des classes distinctes et ne constituent pas encore une simulation unifiée.
- **Tests automatisés** : aucun jeu de tests automatisés n'est fourni dans le projet.
- **Gestion des erreurs** : certaines saisies utilisateur et situations exceptionnelles pourraient bénéficier d'une gestion plus complète.
- **Interface utilisateur** : l'application repose exclusivement sur une interface en ligne de commande.
- **Concurrence** : aucune gestion multithread n'est implémentée.
- **Compilation** : une erreur de syntaxe présente dans `village/Village.java` doit être corrigée avant la compilation de l'ensemble du projet.

Ces éléments constituent des pistes d'amélioration pour renforcer la robustesse, la modularité et la fiabilité de l'application.

---

## 8. Sources et utilisation de l'intelligence artificielle

Les sources consultées ainsi que l'historique des prompts et des utilisations éventuelles d'outils d'intelligence artificielle sont recensés ci-dessous.

https://www.w3schools.com/java/java_user_input.asp
https://www.w3schools.com/java/java_set.asp
https://www.w3schools.com/java/java_iterator.asp
https://www.w3schools.com/java/ref_integer_parseint.asp

https://chatgpt.com/share/6b1b143f-eb04-83ed-9bba-3104bd98b0cd
https://chatgpt.com/share/6b1b15ae-83b0-83eb-84d9-f65adf976e80