# Projet-QualiteDev

## Architecture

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
