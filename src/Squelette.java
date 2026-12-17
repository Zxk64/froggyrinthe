import eko.*;

public class Squelette extends Ennemi {
    public Squelette(int x, int y, Carte carte) {
        super("Squelette", x, y, Etiquette.SQUELETTE, 400); // Vitesse = 400ms
        this.carte = carte;
    }

    private int[] trouverJoueur() {
        for (int y = 0; y < carte.getHauteur(); y++) {
            for (int x = 0; x < carte.getLargeur(); x++) {
                if (carte.getEtiquette(y, x) == Etiquette.JOUEUR) {
                    return new int[]{x, y};
                }
            }
        }
        return null;
    }

    private boolean isValidPosition(int x, int y) {
        return x >= 0 && x < carte.getLargeur() &&
                y >= 0 && y < carte.getHauteur() &&
                carte.getEtiquette(y, x) != Etiquette.MUR;
    }

    @Override
    protected void deplacer() {
        int[] joueurPos = trouverJoueur();
        if (joueurPos == null) {
            return;
        }
        int playerX = joueurPos[0];
        int playerY = joueurPos[1];
        int dx = playerX - getX();
        int dy = playerY - getY();
        int nouveauX = getX();
        int nouveauY = getY();

        if ((dx > dy && dx > -dy) || (dx < dy && dx < -dy)) {
            if (dx > 0) {
                nouveauX += 1;
            } else if (dx < 0) {
                nouveauX -= 1;
            }
            if (isValidPosition(nouveauX, nouveauY)) {
                setPosition(nouveauX, nouveauY, Etiquette.SQUELETTE, '\uEE15');
                return;
            } else {
                nouveauX = getX();
                if (dy > 0) {
                    nouveauY += 1;
                } else if (dy < 0) {
                    nouveauY -= 1;
                }
                if (isValidPosition(nouveauX, nouveauY)) {
                    setPosition(nouveauX, nouveauY, Etiquette.SQUELETTE, '\uEE15');
                    return;
                }
            }
        } else {
            if (dy > 0) {
                nouveauY += 1;
            } else if (dy < 0) {
                nouveauY -= 1;
            }
            if (isValidPosition(nouveauX, nouveauY)) {
                setPosition(nouveauX, nouveauY, Etiquette.SQUELETTE, '\uEE15');
                return;
            } else {
                nouveauY = getY();
                if (dx > 0) {
                    nouveauX += 1;
                } else if (dx < 0) {
                    nouveauX -= 1;
                }
                if (isValidPosition(nouveauX, nouveauY)) {
                    setPosition(nouveauX, nouveauY, Etiquette.SQUELETTE, '\uEE15');
                    return;
                }
            }
        }
    }

    @Override
    protected void dessiner() {
        // Vide si géré ailleurs
    }
}