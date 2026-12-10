# Documentation technique du projet Java

**Projet :** Simulation du village du Père Noël et d'une colonie de lycanthropes  
**Équipe :** Mathieu, Wanfu et Kyle  
**Date :** 10 décembre 2026

# Partie A — Étude de conception

## 1. Contexte et objectifs du projet

Le projet consiste à développer une application Java regroupant deux simulations complémentaires, correspondant aux travaux dirigés TD3 « Java, cas pratique » et TD4 « Algorithmique avancée ».

La première simulation représente un village du Père Noël. Elle repose sur la gestion de personnages, de bâtiments et de leurs interactions. Les personnages disposent de caractéristiques individuelles, telles que leur âge, leur faim, leur fatigue et leur magie de Noël. Selon leur nature, ils peuvent travailler, se divertir ou se comporter comme des êtres fantastiques. Les bâtiments définissent les activités accessibles et les conditions d'accueil des personnages.

Le village est également soumis à une évolution temporelle. Les états des personnages et des bâtiments peuvent évoluer aléatoirement. Le Père Noël intervient pour examiner les bâtiments, demander leur entretien et déplacer les personnages. Le niveau total de magie permet de déterminer l'issue de la simulation.

La seconde simulation porte sur une colonie de lycanthropes. Elle modélise des individus organisés en meutes selon une hiérarchie de domination. Chaque meute possède un couple alpha et des membres de rangs différents. Les interactions comprennent notamment les tentatives de domination, les départs, la reproduction et les communications par hurlements.

L'objectif technique est de proposer une application modulaire, fondée sur les mécanismes de programmation orientée objet de Java. Le projet cherche notamment à exploiter l'héritage, les classes abstraites, les interfaces, la généricité et les collections.

Les deux simulations disposent d'un fonctionnement temporel et d'une interface textuelle permettant à l'utilisateur d'interagir avec elles.

## 2. Architecture générale

Le code est organisé en quatre grands ensembles : `buildings`, `characters`, `enums` et `village`. La gestion des lycanthropes est intégrée à la hiérarchie des personnages, dans un sous-paquetage spécifique.

### 2.1. Paquetage `characters`

Ce paquetage regroupe la modélisation des personnages du village.

La classe abstraite `Character` constitue la base commune. Elle centralise les caractéristiques partagées : nom, sexe, âge, faim, repos et magie de Noël. Elle définit également les opérations communes, notamment la restauration, le repos et la modification de la magie.

Deux classes abstraites spécialisent cette base :

- `Humanoid` représente les personnages humanoïdes ;
- `Creature` représente les créatures.

Le paquetage `humanoids` contient les spécialisations `Elf`, `PostalElf`, `ChristmasFairy` et `VisitorChild`.

Le paquetage `creatures` contient `Reindeer`, `LivingSnowman`, `NorthernSpirit` et une première classe `Lycanthrope`, qui représente le lycanthrope dans le contexte du village.

Le sous-paquetage `interfaces` définit trois interfaces fonctionnelles :

- `Entertainable` pour les personnages pouvant se divertir ;
- `Workable` pour ceux pouvant travailler ;
- `FantasticalBeing` pour ceux pouvant effectuer des activités fantastiques.

Enfin, le sous-paquetage `creatures.lycanthropes` contient la modélisation approfondie de la colonie. Il possède sa propre classe `Lycanthrope`, qui étend `Creature` et implémente `FantasticalBeing`.

Cette séparation permet de distinguer la représentation générale du lycanthrope dans le village de sa modélisation détaillée dans le TD4.

### 2.2. Paquetage `buildings`

Ce paquetage regroupe les différents bâtiments du village.

La classe abstraite `Building` centralise les caractéristiques communes : nom, superficie, capacité d'accueil, propreté et personnages présents.

Elle définit les opérations générales d'affichage, d'accueil, de retrait de personnages et d'entretien.

Les spécialisations correspondent aux différents bâtiments du sujet :

- `SantaHouse` : maison du Père Noël ;
- `ClockTower` : tour de l'horloge ;
- `DormitoryChalet` : chalet dortoir ;
- `Enclosure` : enclos destiné aux créatures ;
- `CandyStore` : confiserie ;
- `Workshop` : atelier de fabrication ;
- `PostOffice` : bureau de poste ;
- `MagicSchool` : école de magie ;
- `ToyShop` : boutique de jouets ;
- `Playground` : aire de jeux ;
- `Storage` : réserve de nourriture.

Chaque classe spécialisée adapte les règles d'accueil et les comportements associés à son bâtiment.

### 2.3. Paquetage `enums`

Ce paquetage rassemble les énumérations utilisées dans les différentes parties du programme.

Il contient six types :

- `AgeCategory` : catégorie d'âge des lycanthropes ;
- `CleanlinessLevel` : niveau de propreté des bâtiments ;
- `DominanceRank` : rang hiérarchique des lycanthropes ;
- `Food` : types de nourriture ;
- `Gender` : sexe des personnages ;
- `HowlType` : types de hurlements.

Ces énumérations permettent de représenter des valeurs prédéfinies et de limiter les incohérences liées à l'utilisation de chaînes de caractères.

### 2.4. Paquetage `village`

Ce paquetage contient la gestion générale du village et son interface utilisateur.

La classe `Village` représente le village du Père Noël. Elle conserve les bâtiments, calcule les capacités utilisées et le niveau total de magie. Elle assure également la simulation temporelle, notamment les événements aléatoires et les rencontres funèbres.

La classe `SantaClaus` représente le Père Noël. Elle permet d'examiner les bâtiments, de demander leur entretien et de transférer les personnages. Son instance est obtenue au moyen d'une méthode statique `getInstance()`.

Enfin, `Simulation` constitue un point d'entrée pour créer un village par défaut et lancer sa simulation.

## 3. Conception orientée objet : diagrammes de classes

Généré avec gitdiagram voici le diagramme de classe complet du projet :

[![Architecture diagram of mathieugaydon/projet_qualite_dev](https://gitdiagram.com/mathieugaydon/projet_qualite_dev/diagram.png)](https://gitdiagram.com/mathieugaydon/projet_qualite_dev?utm_source=readme&utm_medium=picture)


## 4. Correspondance entre les concepts Java demandés et leur implémentation

Le tableau suivant distingue les concepts effectivement présents des concepts absents du code.

| Concept Java demandé | Emplacement dans le code | Justification |
|---|---|---|
| Héritage | `Character`, `Humanoid`, `Creature`, spécialisations ; `Building` et ses spécialisations | Mutualisation des caractéristiques et spécialisation des comportements. |
| Classes abstraites | `Character`, `Humanoid`, `Creature`, `Building` | Définition de bases communes non destinées à être instanciées directement. |
| Interfaces | `Entertainable`, `Workable`, `FantasticalBeing` | Définition de capacités partagées par différentes classes. |
| Généricité | `List<Character>`, `List<Lycanthrope>`, `Set<Lycanthrope>`, `Class<? extends Creature>` | Typage des collections et limitation des types manipulés. |
| Types scellés | **Absent** | Aucun emploi de `sealed`, `permits` ou `non-sealed`. |
| Collections et itérateurs | `ArrayList`, `HashSet`, `List`, `Set`, `Iterator` | Gestion des personnages, des meutes et des individus solitaires. |
| Exceptions | `IllegalArgumentException` dans `Pack.registerEnclosure()` et `LycanthropeColony.addPack()` | Signalement de paramètres ou de situations incompatibles. |
| Modèles de conception | `SantaClaus` | Singleton : constructeur privé, instance statique et méthode `getInstance()`. |
| Threads | **Absent** | Aucun mécanisme de création ou de gestion de threads. |
| Tri | `LycanthropeColony.createPack()` | Algorithme de tri par sélection pour ordonner les lycanthropes selon leur niveau. |

**Précisions :**

- Les collections sont utilisées dans les deux simulations. Le village utilise notamment des `ArrayList` et des `HashSet`. La colonie utilise une liste de meutes et un ensemble de solitaires.
- L'itérateur permet de parcourir et de retirer des individus solitaires lors de la création d'une meute.
- Le tri par sélection est réalisé directement dans `createPack()`. Il classe les individus par niveau décroissant.
- Le modèle Singleton est effectivement identifiable dans `SantaClaus`. Aucun autre modèle de conception n'est revendiqué ici.
- Les simulations temporelles ne reposent pas sur des threads. Elles sont exécutées dans des boucles de contrôle classiques.

## 5. Règles de gestion retenues pour les lycanthropes

Les spécifications du TD4 laissent certaines règles ouvertes à l'interprétation. Les choix présentés ci-dessous correspondent aux implémentations réellement présentes.

### 5.1. Calcul du niveau

La méthode `getLevel()` de la classe `Lycanthrope` calcule le niveau à partir de quatre éléments :

\[
N = B + F + D - R
\]

Avec :

- \(B\) : bonus correspondant à la catégorie d'âge ;
- \(F\) : force ;
- \(D\) : facteur de domination ;
- \(R\) : pénalité correspondant à l'indice du rang.

Lorsque le lycanthrope est solitaire et ne possède pas de rang, la pénalité est nulle.

Ce calcul permet de prendre en compte simultanément les capacités physiques et la position hiérarchique de l'individu.

### 5.2. Domination et soumission

La domination est gérée par `tryToDominate()`.

Une tentative est ignorée si :

- l'agresseur est solitaire ;
- la cible est solitaire ;
- la cible est une femelle alpha ;
- la force de l'agresseur, augmentée de son impétuosité, est inférieure à celle de la cible.

Si ces conditions sont respectées, la domination réussit lorsque le niveau de l'agresseur est strictement supérieur à celui de sa cible, ou lorsque la cible possède le rang oméga.

En cas de réussite, le facteur de domination de l'agresseur augmente de 1 et celui de la cible diminue de 1. Les rangs sont échangés lorsque le rang de l'agresseur est inférieur dans l'ordre des indices de l'énumération.

En cas d'échec, la cible devient agressive et son facteur de domination diminue de 1.

### 5.3. Couple alpha

La constitution initiale du couple alpha repose sur la recherche des adultes les plus forts de chaque sexe.

Le mâle alpha est donc le mâle adulte ayant la force la plus élevée. La femelle alpha est sélectionnée selon le même principe.

Le code prévoit également le renouvellement du couple lorsqu'un autre mâle domine le mâle alpha.

Lors de ce renouvellement, le choix de la femelle repose sur son niveau et non uniquement sur sa force. L'ancienne femelle alpha peut donc conserver sa position.

### 5.4. Évolution naturelle de la hiérarchie

La méthode `decreaseDominationRanksNaturally()` diminue progressivement le facteur de domination des membres qui ne sont pas alpha ou oméga.

Lorsque ce facteur devient strictement inférieur à −5, le membre peut perdre un rang, à condition de ne pas être le dernier individu de son sexe à occuper ce rang. Son facteur de domination est alors réinitialisé à zéro.

La méthode `declareOmegaMembers()` attribue ensuite le rang oméga aux membres ayant le facteur de domination minimal de la meute.

**Écart avec le sujet :** le TD4 définit les omégas comme des adultes dont la force est insuffisante par rapport à la moyenne du groupe. Le code retient un autre critère : le facteur de domination minimal. Il s'agit donc d'une simplification de la règle initiale.

### 5.5. Reproduction

La reproduction est déclenchée par `launchReproduction(boolean breedingSeason)` dans `Pack`.

Elle nécessite deux conditions :

- la saison des amours doit être active ;
- un couple alpha doit exister.

La taille de la portée est tirée aléatoirement entre un et sept individus.

Les jeunes reçoivent des caractéristiques générées aléatoirement, notamment leur sexe, leur force et leur impétuosité.

Leur rang est β si aucun membre de la meute ne possède déjà ce rang. Dans le cas contraire, ils reçoivent le rang γ.

La création des jeunes est réalisée par `AlphaCouple.reproduce()`.

### 5.6. Hurlements

Les hurlements sont représentés par la classe `Howl`. Chaque objet contient un type, un émetteur et une cible éventuelle.

Les types sont définis dans `HowlType` :

- `PACK` : communication liée à l'appartenance à une meute ;
- `DOMINATION` : expression d'une tentative de domination ;
- `SUBMISSION` : réponse de soumission ;
- `AGGRESSION` : réponse agressive.

La méthode `hear()` permet à un lycanthrope de recevoir un hurlement et de déterminer sa réponse.

Pour un hurlement de meute, les individus appartenant à la même meute peuvent répondre par un hurlement du même type. Les membres d'autres meutes peuvent également répondre selon une probabilité aléatoire.

Pour un hurlement de domination qui le cible, le lycanthrope répond par une soumission si l'émetteur possède un niveau supérieur. Dans le cas contraire, il répond par de l'agressivité.

Les réponses ne déclenchent pas de nouvelles réponses en cascade.

### 5.7. Départ d'une meute et transformation

Un lycanthrope peut devenir solitaire lorsqu'il quitte sa meute. La méthode `disperse()` prévoit notamment ce départ pour les individus oméga ou ceux ayant échoué lors d'un défi contre le mâle alpha.

La transformation en humain est également implémentée. Elle peut entraîner le départ définitif du lycanthrope de son enclos et de sa meute, selon le résultat d'un tirage dépendant de son niveau.

# Partie B — Clôture du travail

## 6. Synthèse du travail réalisé

Le projet a été réalisé en trinôme, avec une répartition du développement par modules afin de permettre le travail en parallèle.

Les deux parties du projet ont été intégrées dans une même application Java.

Le TD3 a permis de développer la simulation du village du Père Noël. Cette partie comprend les personnages, les bâtiments, le Père Noël et la gestion du village. Les principales interactions entre personnages et bâtiments sont implémentées. Le village dispose également d'une simulation temporelle qui fait évoluer aléatoirement les personnages, les bâtiments et les événements.

Le TD4 a permis de développer la simulation d'une colonie de lycanthropes. Cette partie comprend les individus, les meutes, le couple alpha, la hiérarchie, la reproduction, les hurlements et la gestion des individus solitaires. Une simulation temporelle permet de faire évoluer la colonie au fil des cycles.

Les deux applications disposent d'une interface en ligne de commande. L'utilisateur peut consulter les informations et déclencher différentes actions.

## 7. Répartition du travail

Le développement a été réparti entre les trois membres du groupe selon les responsabilités suivantes.

| Membre | Travail réalisé |
|---|---|
| Wanfu | Développement du TD3 : personnages, bâtiments, Père Noël et village. |
| Mathieu | Développement des lycanthropes et du couple alpha. |
| Kyle | Développement des meutes et de la colonie de lycanthropes. |

Cette répartition par modules a permis de développer plusieurs parties simultanément. Les différentes contributions ont ensuite été intégrées dans le projet commun.

## 8. Bilan technique

### 8.1. Éléments réalisés

Le projet comporte plusieurs éléments importants :

- Une architecture organisée en paquetages.
- Une hiérarchie de classes fondée sur l'héritage.
- Plusieurs classes abstraites et interfaces.
- Des collections génériques pour gérer les personnages et les meutes.
- Des énumérations pour représenter les états et catégories.
- Un algorithme de tri par sélection.
- Des mécanismes de gestion des exceptions.
- Une implémentation du modèle Singleton pour le Père Noël.
- Deux simulations temporelles fonctionnelles dans leur structure générale.

La séparation des responsabilités entre les classes facilite la compréhension et la maintenance du code.

Les simulations permettent également de mettre en pratique plusieurs notions de programmation orientée objet et de manipulation des structures de données.

### 8.2. Éléments non réalisés

Certains éléments demandés dans le cadre du projet n'ont pas été intégrés.

| Élément | État | Conséquence |
|---|---|---|
| Maven (`pom.xml`) | Non réalisé | Absence de gestion du projet par Maven. |
| Tests unitaires JUnit | Non réalisés | Absence de validation automatisée des méthodes. |
| JaCoCo | Non réalisé | Aucun indicateur de couverture des tests. |
| Intégration continue | Non réalisée | Absence d'exécution automatique des vérifications lors des modifications. |
| Types scellés | Absents | Ce concept Java n'est pas exploité. |
| Threads | Absents | Les simulations ne reposent pas sur une exécution multithread. |

Ces absences constituent des limites au regard des objectifs de qualité logicielle définis dans le sujet.

### 8.3. Fonctionnement des simulations

Les deux simulations temporelles ont été développées.

Dans le village, `Village.simulateStep()` gère les événements d'un cycle : évolution des personnages, dégradation de la propreté, réapprovisionnement des réserves, émission de sons et rencontres funèbres. Le Père Noël peut ensuite intervenir.

Dans la colonie, `LycanthropeColony.stepSimulation()` gère notamment :

- la création éventuelle de nouvelles meutes ;
- la reproduction pendant la saison des amours ;
- l'évolution naturelle des rangs ;
- le vieillissement des individus ;
- la génération de hurlements ;
- les transformations en humains.

La saison des amours est déterminée à partir du numéro du cycle. Elle intervient tous les trois cycles. La création éventuelle d'une nouvelle meute est, quant à elle, envisagée tous les cinq cycles.

Les simulations constituent donc une partie effectivement développée du projet. Elles pourraient néanmoins faire l'objet de vérifications supplémentaires et d'un équilibrage plus approfondi.

## 9. Problèmes rencontrés

### 9.1. Conflits lors de l'utilisation de Git

Le développement en parallèle a occasionné des conflits Git.

Certains fichiers ont été modifiés simultanément par plusieurs membres du groupe. Leur fusion a parfois nécessité une intervention manuelle afin de conserver les modifications pertinentes.

Ces difficultés ont notamment concerné l'intégration des modules développés séparément.

### 9.2. Ambiguïtés des spécifications

Les sujets des TD comportaient plusieurs règles insuffisamment détaillées.

Cela a nécessité des choix d'interprétation, notamment pour le calcul du niveau des lycanthropes, la gestion de la domination, la constitution du couple alpha et la désignation des omégas.

Certaines règles ont donc été simplifiées ou adaptées pour obtenir un fonctionnement cohérent dans le programme.

### 9.3. Intégration des modules

La répartition du travail a permis d'avancer simultanément sur plusieurs fonctionnalités. Cependant, elle a également rendu nécessaire une phase d'intégration entre les différentes contributions.

Les classes développées séparément devaient respecter des interfaces communes et des conventions de programmation compatibles.

Cette étape a demandé des ajustements afin de garantir la cohérence de l'ensemble.

### 9.4 Organisation du temps

Par rapport au sujet demandé et au temps qui nous était fourni nous avons du faire certaines concessions en ce qui concerne ce qui était réalisable.

C'est pour cela que certaines parties comme les tests unitaires ne sont pas présentes en raison d'une mauvaise gestion du temps de notre part.

## 10. Méthode de travail et gestion de projet

Le groupe a adopté une méthode de développement itérative.

Les fonctionnalités ont été réparties en modules, puis développées progressivement. Chaque membre a travaillé sur sa partie en utilisant des branches Git distinctes.

GitHub a servi à centraliser le code source et à gérer les différentes contributions.

Les GitHub Issues ont également été utilisées pour organiser le travail, suivre les tâches et identifier les éléments restant à réaliser.

Cette méthode a facilité le travail en parallèle et permis de conserver un historique des modifications.

Cependant, les conflits rencontrés montrent qu'une coordination plus régulière des modifications et des intégrations aurait été bénéfique.

## 11. Écarts entre les prévisions et le résultat obtenu

Le projet répond à une grande partie des objectifs fonctionnels des deux TD.

Les personnages, les bâtiments, la gestion du village et les mécanismes principaux de la colonie de lycanthropes ont été développés.

Les deux simulations temporelles sont également présentes, contrairement à ce qui avait été initialement envisagé dans le bilan prévisionnel.

Les principaux écarts concernent davantage la qualité et l'outillage du développement que l'absence des fonctionnalités centrales.

En particulier, les tests automatisés, la mesure de couverture du code et l'intégration continue n'ont pas été mis en place.

Par ailleurs, certains choix de modélisation s'écartent des règles initiales. C'est notamment le cas de la désignation des lycanthropes omégas, fondée sur le facteur de domination minimal plutôt que sur la force moyenne du groupe.

Enfin, les simulations n'ont pas bénéficié d'une campagne de tests suffisamment structurée pour garantir tous les comportements dans les différentes situations possibles.

## 12. Mesures d'amélioration

Plusieurs améliorations pourraient être apportées pour renforcer la qualité, la fiabilité et la maintenabilité du projet.

### 12.1. Mettre en place des tests unitaires

La première amélioration consisterait à intégrer JUnit afin de vérifier automatiquement les principales méthodes.

Des tests devraient notamment couvrir :

- le calcul du niveau des lycanthropes ;
- les tentatives de domination et les échanges de rangs ;
- la constitution et le renouvellement du couple alpha ;
- les conditions de reproduction ;
- les règles d'accueil des bâtiments ;
- les transferts de personnages ;
- les conditions de victoire et de défaite du village.

Ces tests permettraient de détecter plus rapidement les régressions lors des modifications du code.

### 12.2. Ajouter Maven et JaCoCo

L'intégration de Maven permettrait de centraliser la configuration du projet et de faciliter la compilation ainsi que l'exécution des tests.

JaCoCo pourrait ensuite être utilisé pour mesurer la couverture du code par les tests unitaires.

Ces outils permettraient d'améliorer le suivi de la qualité technique et d'identifier les parties insuffisamment vérifiées.

### 12.3. Mettre en place une intégration continue

Une solution d'intégration continue pourrait être configurée sur le dépôt GitHub.

À chaque modification importante, le système pourrait automatiquement :

- compiler le projet ;
- exécuter les tests unitaires ;
- produire un rapport de couverture ;
- signaler les erreurs éventuelles.

Cette démarche limiterait les risques de régression et faciliterait l'intégration des contributions.

### 12.4. Approfondir les simulations

Les simulations pourraient être améliorées par des scénarios de tests plus nombreux et un équilibrage plus approfondi.

Pour le village, il serait notamment intéressant de vérifier les différentes conditions de victoire et de défaite ainsi que les conséquences des événements aléatoires.

Pour la colonie, les évolutions hiérarchiques, les départs, les transformations et les reproductions pourraient être vérifiés sur plusieurs cycles successifs.

Il serait également pertinent de rapprocher certaines règles de gestion des spécifications initiales, notamment le critère de désignation des omégas.

### 12.5. Améliorer la coordination du développement

Enfin, une meilleure coordination pourrait réduire les difficultés rencontrées lors des intégrations.

Il serait utile de :

- définir plus précisément les responsabilités de chaque module ;
- limiter les modifications simultanées des mêmes fichiers ;
- intégrer régulièrement les branches ;
- vérifier la compilation après chaque intégration ;
- formaliser les décisions prises lorsque les spécifications sont ambiguës.

Ces mesures permettraient de rendre le développement collectif plus fluide et de réduire les risques de conflits.

## 13. Conclusion générale

Ce projet a permis de mettre en application les principaux concepts de la programmation orientée objet en Java à travers deux simulations complémentaires.

La première partie modélise un village du Père Noël avec ses personnages, ses bâtiments et ses interactions. La seconde représente une colonie de lycanthropes organisée autour de meutes et d'une hiérarchie sociale.

Le travail en trinôme et la répartition par modules ont permis de développer les différentes fonctionnalités en parallèle. L'utilisation de GitHub et de GitHub Issues a facilité le suivi et la centralisation du travail.

Malgré les difficultés liées aux conflits Git, aux ambiguïtés des spécifications et à l'intégration des modules, les principales fonctionnalités des deux applications ont été réalisées.

Le projet pourrait toutefois être renforcé par l'ajout de tests unitaires, d'outils d'analyse de couverture et d'une intégration continue. Ces améliorations constitueraient une étape importante pour augmenter sa robustesse et sa qualité logicielle.

## Références documentaires

- Sujet général du projet, version 7.3.2.
- TD3 : Java, cas pratique, version 5.0.0.
- TD4 : Algorithmique avancée, version 3.2.0.
