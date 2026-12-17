import eko.*;

public class Fantome extends Ennemi {
    private enum Direction {
        HAUT, BAS, GAUCHE, DROITE
    }
    private Direction direction;
    private final boolean deplacementVertical;

    public Fantome(int x, int y, Carte carte, boolean deplacementVertical) {
        super("Fantome", x, y, Etiquette.ENNEMI, 500); // Vitesse = 500ms
        this.carte = carte;
        this.deplacementVertical = deplacementVertical;
        if (deplacementVertical) {
            direction = Direction.BAS;
        } else {
            direction = Direction.DROITE;
        }
    }

    @Override
    protected void deplacer() {
        int nouveauX = getX();
        int nouveauY = getY();
        boolean changementDirection = false;

        if (deplacementVertical) {
            if (direction == Direction.HAUT) {
                nouveauY--;
                if (nouveauY < 0 || carte.getEtiquette(nouveauY, nouveauX) == Etiquette.MUR) {
                    direction = Direction.BAS;
                    changementDirection = true;
                }
            } else {
                nouveauY++;
                if (nouveauY >= carte.getHauteur() || carte.getEtiquette(nouveauY, nouveauX) == Etiquette.MUR) {
                    direction = Direction.HAUT;
                    changementDirection = true;
                }
            }
        } else {
            if (direction == Direction.GAUCHE) {
                nouveauX--;
                if (nouveauX < 0 || carte.getEtiquette(nouveauY, nouveauX) == Etiquette.MUR) {
                    direction = Direction.DROITE;
                    changementDirection = true;
                }
            } else {
                nouveauX++;
                if (nouveauX >= carte.getLargeur() || carte.getEtiquette(nouveauY, nouveauX) == Etiquette.MUR) {
                    direction = Direction.GAUCHE;
                    changementDirection = true;
                }
            }
        }

        if (!changementDirection) {
            setPosition(nouveauX, nouveauY, Etiquette.FANTOME, '\uEEFE');
        }
    }

    @Override
    protected void dessiner() {

    }
}