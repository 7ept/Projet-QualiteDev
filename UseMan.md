# Manuel d'Utilisation — Simulation du Village du Père Noël

> **Objectif de victoire :** Pour gagner dans ce jeu il faut assembler 600 Points de magie au total.

## Scénarios d'utilisation pas à pas

### Scénario 1 : Inspection de l'état des bâtiments et des travailleurs

**Objectif :** Vérifier la propreté des locaux et ses caractéristiques.

![alt text](docs/image.png)

>Ensuite saisissez 1 et validez avec Entrée.

>Vous aurez la liste des bâtiments qui s'affiche :

![alt text](docs/image-1.png)

>Saisissez 5 pour examiner le Confectionery.

Normalement la console affiche toutes les caractéristiques du bâtiment notamment la superficie, la capacité d'accueil, si c'est ouvert, la propreté.

![alt text](docs/image-2.png)


### Scénario 2 : Maintenance et nettoyage d'un bâtiment dégradé

**Objectif :** Remettre en état de propreté ("GOOD") un bâtiment devenu sale ("BAD") suite aux activités ou aux événements aléatoires ("BuildingEventManager").

1. Repérez dans l'affichage du village un bâtiment dont la propreté est 'BAD' et dont le nombre de présents est '0' (un bâtiment occupé ou propre ne peut pas être entretenu).

   ![alt text](docs/image-3.png)

2. Dans le menu du tour, saisissez '2' (*Entretenir un bâtiment*) puis validez :

  > Vous aurez donc la liste des bâtiments du village.

   ![alt text](docs/image-4.png)

   > Choisissez un bâtiment à entretenir :

   >Choisissez le bâtiment voulu.

   >Vous aurez 3 résultats différents :

   ![alt text](docs/image-5.png)

> Ici on constate que le bâtiment est GOOD.



### Scénario 3 : Gestion des rencontres funèbres ("EncounterManager")

**Objectif :** Comprendre et anticiper les rencontres dangereuses entre créatures prédatrices et humanoïdes au sein d'un même lieu ("EncounterManager.resolveEncounters").

1. **Conditions de déclenchement :**
   * La liste des personnages présents ("characters") doit contenir **au moins un prédateur** ("Creature" non "Humanoid", par exemple un "Lycanthrope", un "Goblin" ou un "Reindeer") **et au moins un humanoïde** ("Santa" ou "VisitingChild").
   * Si l'un des deux groupes est absent, aucune rencontre ne se produit ("EncounterResult.noEncounter()").

>Pour cela lançons le jeu :

![](docs/image-6.png)

>Nous allons donc déplacer un humain dans un lieu où il y a un monstre :

![](docs/image-7.png)

>On choisit Léo et ensuite vous aurez le choix du lieu auquel vous voulez déplacer votre personnage :

![alt text](docs/image-8.png)

>Nous choisissons le playground et nous avons un message qui confirme bien le lieu :

![alt text](docs/image-9.png)

>Ensuite nous allons faire un tour passer car l'action est effectuée au tour suivant donc nous appuyons sur terminer le tour :

![alt text](docs/image-10.png)

> Ici on voit bien que Léo a été dévoré.


### Scénario 4 : Code de triche comme GTA (nos concurrents)"

**Objectif :** Gagner la partie très très facilement.

Peu importe le tour, si vous avez un ego surdimensionné et que vous n'avez pas envie de perdre votre partie grâce à un certain code, vous pouvez gagner automatiquement la partie. Pour cela entrez ce code ci-dessous :

![alt text](docs/image-11.png)

>Faites Entrée et GG à vous, voici ce que vous aurez :

![alt text](docs/image-12.png)