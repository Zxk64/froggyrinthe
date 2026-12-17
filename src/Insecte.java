import eko.*;

public class Insecte extends Ennemi {
    private enum Direction {
        HAUT, BAS, GAUCHE, DROITE
    }
    private Direction direction;

    public Insecte(int x, int y, Carte carte) {
        super("Insecte", x, y, Etiquette.ENNEMI, 100); // Vitesse = 100ms
        this.carte = carte;
        this.direction = Direction.HAUT;
    }

    @Override
    protected void deplacer() {
        Direction[] directionsEssayer;
        switch (direction) {
            case HAUT:
                directionsEssayer = new Direction[]{Direction.GAUCHE, Direction.HAUT, Direction.DROITE, Direction.BAS};
                break;
            case DROITE:
                directionsEssayer = new Direction[]{Direction.HAUT, Direction.DROITE, Direction.BAS, Direction.GAUCHE};
                break;
            case BAS:
                directionsEssayer = new Direction[]{Direction.DROITE, Direction.BAS, Direction.GAUCHE, Direction.HAUT};
                break;
            case GAUCHE:
                directionsEssayer = new Direction[]{Direction.BAS, Direction.GAUCHE, Direction.HAUT, Direction.DROITE};
                break;
            default:
                return;
        }

        for (Direction dir : directionsEssayer) {
            int dx = 0, dy = 0;
            switch (dir) {
                case HAUT: dy = -1; break;
                case BAS: dy = 1; break;
                case GAUCHE: dx = -1; break;
                case DROITE: dx = 1; break;
            }
            int nouveauX = getX() + dx;
            int nouveauY = getY() + dy;
            if (nouveauX >= 0 && nouveauX < carte.getLargeur() &&
                    nouveauY >= 0 && nouveauY < carte.getHauteur() &&
                    carte.getEtiquette(nouveauY, nouveauX) != Etiquette.MUR &&
                    carte.getEtiquette(nouveauY, nouveauX) != Etiquette.DEBUT &&
                    carte.getEtiquette(nouveauY, nouveauX) != Etiquette.SORTIE) {
                setPosition(nouveauX, nouveauY, Etiquette.ENNEMI, '\uF188');
                direction = dir;
                return;
            }
        }
    }

    @Override
    protected void dessiner() {
        // Vide si géré ailleurs
    }
}