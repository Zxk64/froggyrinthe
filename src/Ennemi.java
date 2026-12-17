import eko.*;

public abstract class Ennemi extends ObjetJeu {
    protected final int vitesse; // Temps en millisecondes entre chaque déplacement
    protected long tempsEcouleDepuisDernierDeplacement;
    protected Carte carte;

    public Ennemi(String nom, int x, int y, Etiquette etiquette, int vitesse) {
        super(nom, x, y, etiquette);
        this.vitesse = vitesse;
        this.tempsEcouleDepuisDernierDeplacement = 0;
        this.carte = carte;
    }

    @Override
    protected void mettreAJour(long deltaTemps) {
        tempsEcouleDepuisDernierDeplacement += deltaTemps;
        if (tempsEcouleDepuisDernierDeplacement >= vitesse) {
            tempsEcouleDepuisDernierDeplacement = 0;
            deplacer();
        }
    }

    protected void setPosition(int x, int y, Etiquette etiquette, char caractere) {
        // Effacer l'ancienne position
        carte.setCase(getY(), getX(), Etiquette.SOL);
        carte.setCase2(getY(), getX(), ' ');

        // Mettre à jour la position
        super.position.x = x;
        super.position.y = y;

        // Définir la nouvelle position
        carte.setCase(y, x, etiquette);
        carte.setCase2(y, x, caractere);
    }

    protected abstract void deplacer();

    @Override
    protected abstract void dessiner();
}