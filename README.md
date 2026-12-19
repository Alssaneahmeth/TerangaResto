# TerangaResto

Application Java de gestion des commandes d'un restaurant.
Projet de L2 TDSI, UCAD.

## Fonctionnalités
- Gestion du menu (plats, catégories)
- Prise de commandes par table et par serveur
- Suivi du statut des commandes
- Calcul du total et facturation

## Technologies
- Java 17, Maven
- SQLite (fichier `restaurant.db`, créé automatiquement)
- JavaFX (interface graphique)

## Architecture
- `model` : classes métier
- `service` : logique métier
- `dao` : persistance (SQLite)
- `ui` : interface graphique

## Lancer le projet
```bash
git clone <url-du-depot>
cd TerangaResto
mvn compile
```
