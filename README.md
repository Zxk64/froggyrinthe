# Froggyrinthe

Jeu de labyrinthe en Java fait dans le cours Programmation orientée objet 2 au Collège de Bois-de-Boulogne (hiver 2025).

Le joueur se déplace de salle en salle, ramasse des clés et des potions et doit éviter les ennemis (fantômes, squelettes, insectes).

## Ce que le projet montre
- héritage : `ObjetJeu` → `Personnage`, `Ennemi` → `Fantome`, `Squelette`, `Insecte`
- interface `Collisionnable` pour gérer les collisions
- les salles sont chargées à partir de fichiers texte (`salles/`)
- un gestionnaire qui s'occupe de tous les objets du jeu

## Lancer le projet
1. Ouvrir le dossier dans IntelliJ
2. Ajouter `lib/eko.jar` comme librairie du projet (moteur de jeu fourni dans le cours)
3. Lancer `src/Main.java`
