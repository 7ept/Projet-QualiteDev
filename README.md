# Projet-QualiteDev - Simulation d'un Village du Pere Noel

Projet Java en groupe sur la simulation d'un village du Pere Noel : personnages, creatures et lycanthropes, batiments, evenements, gestion de la nourriture et du village ainsi que simulation.

L'idée a été de relier ces differentes parties avec des classes abstraites, des interfaces et des enums pour éviter de tout dupliquer et garder une base claire.

## Auteurs et contexte

Projet realisé en groupe dans le cadre du module **Qualite de développement** en 2eme année de **BUT Informatique**

Groupe
Yannick Ait Ammar
Kenzi Yacini
Salah Bouhmehdi
Ordas Ethan

## Organisation du projet

On a découpé le code  par package ou chaque dossier regroupe un aspect du projet pour s'y retrouver plus facilement pour cela nous avons  les héritage, les classes abstraites, interfaces , enums   et les états communs . 

Comme demandé dans la ressourcerie nous avons également utilisé certaines fonctionnalités tel que des iterators ,  ArrayList, Collection , Hashmap , Object

Notre simulation se joue en tour par tour avec un nombre d'action limité cependant il se peut que certaines action soit effectuer sans l'accord du joueur afin de rendre la simulation plus imprévisible.

Voici les différentes classe java que nous avons implémenter ci dessous .

Tout d'abord tout les classe sont regrouper dans un package com.santavillage
 
"character" : personnages, créatures et lycanthropes, avec notamment "Character", "Humanoid", "Creature", "FantasticBeing", les interfaces "Worker" et "Entertainer", "Santa", "VisitingChild", "PostalElf", "ChristmasFairy", "Goblin", "MischievousGoblin", "LivingSnowman", "NorthernSpirit", "Reindeer", "Lycanthrope" et "Pack".

les enums "AgeCategory", "Gender" , "FoodType", "Howls" et "Hierarchy",
"batiment" : les batiments et lieux avec leur état de propreté ("Cleanliness"), autour de "Building" et "UnoccupiableBuilding", ainsi que "ClockTower", "Confectionery", "DormitoryChalet", "Enclosure", "EntertainmentPlace", "MagicSchool", "Playground", "PostOffice", "RestPlace", "Storehouse", "ToyShop", "WorkPlace" et "Workshop".

"event" : gestion des événements avec "AbstractEventManager", "BuildingEventManager", "CharacterEventManager" et "ReserveEventManager", plus les sous-dossiers "encounter" et "state".

"food" : gestion de la nourriture avec "FoodType".

"village" : gestion globale du village avec "SantaClausVillage".

## architecture du projet
<!-- TREE:START -->
```text
Projet-QualiteDev/
├── docs/
│   ├── santaClausVillageClass.png
│   └── SimulationClass.jpeg
├── src/
│   └── com/
│       └── santavillage/
│           ├── building/
│           │   ├── Building.java
│           │   ├── Cleanliness.java
│           │   ├── ClockTower.java
│           │   ├── Confectionery.java
│           │   ├── DormitoryChalet.java
│           │   ├── Enclosure.java
│           │   ├── EntertainmentPlace.java
│           │   ├── MagicSchool.java
│           │   ├── Playground.java
│           │   ├── PostOffice.java
│           │   ├── RestPlace.java
│           │   ├── Storehouse.java
│           │   ├── ToyShop.java
│           │   ├── UnoccupiableBuilding.java
│           │   ├── WorkPlace.java
│           │   └── Workshop.java
│           ├── character/
│           │   ├── AgeCategory.java
│           │   ├── Character.java
│           │   ├── ChristmasFairy.java
│           │   ├── Creature.java
│           │   ├── Entertainer.java
│           │   ├── FantasticBeing.java
│           │   ├── Gender.java
│           │   ├── Goblin.java
│           │   ├── Hierarchy.java
│           │   ├── Howl.java
│           │   ├── Howls.java
│           │   ├── Humanoid.java
│           │   ├── LivingSnowman.java
│           │   ├── Lycanthrope.java
│           │   ├── MischievousGoblin.java
│           │   ├── NorthernSpirit.java
│           │   ├── Pack.java
│           │   ├── PostalElf.java
│           │   ├── Reindeer.java
│           │   ├── Santa.java
│           │   ├── VisitingChild.java
│           │   └── Worker.java
│           ├── event/
│           │   ├── encounter/
│           │   │   ├── EncounterManager.java
│           │   │   ├── EncounterOutcome.java
│           │   │   └── EncounterResult.java
│           │   ├── state/
│           │   │   ├── CharacterState.java
│           │   │   ├── ExhaustedState.java
│           │   │   ├── HungryState.java
│           │   │   ├── MeltingState.java
│           │   │   ├── NormalState.java
│           │   │   └── PranksterState.java
│           │   ├── AbstractEventManager.java
│           │   ├── BuildingEventManager.java
│           │   ├── CharacterEventManager.java
│           │   └── ReserveEventManager.java
│           ├── food/
│           │   └── FoodType.java
│           └── village/
│               ├── SantaClausVillage.java
│               └── Simulation.java
├── test/
│   ├── BuildingEventManagerTest.java
│   ├── CharacterEventManagerTest.java
│   ├── CharacterTest.java
│   ├── EncounterManagerTest.java
│   ├── LycanthropeTest.java
│   └── ReserveEventManagerTest.java
└── README.md
```
<!-- TREE:END -->


## Ce qu'il reste a ameliorer

Afin d'améliorer le projet nous avons eu comme idée d'ajouter d'autres design patterns ainsi que pousser d'avantage les tests JUnit 5 sur les interactions entre batiments, événements et meutes.
Nous aurions aimer également améliorer les évènements aléatoires afin de rendre la simulation encore plus imprévisible et aussi donc rendre cette simulation plus réaliste . Pour cela on aurait pu par exemple ajouter de nouveaux états

## Documentation
* [Manuel d'utilisation (`UseMan.md`)](UseMan.md)
