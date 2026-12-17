import eko.*;

public class Cle extends Item implements Collisionnable {
    private final Carte carte;

    public Cle(int x, int y, Carte carte) {
        super("Cle", x, y, Etiquette.ITEM);
        this.carte = carte;
    }

    @Override
    public void gererCollisionAvec(ObjetJeu autre) {
        if (autre instanceof Personnage) {
            // Jouer le son de collecte de la clé
            EKOSon musiqueCle = EKOAudio.charger("musiques/musiqueCle.wav");
            EKOAudio.jouer(musiqueCle, false);

            // Marquer la clé comme collectée
            ((Personnage) autre).setAvoirCle(true);

            // Supprimer la clé de la carte
            carte.setCase(position.y, position.x, Etiquette.SOL);
            carte.setCase2(position.y, position.x, ' ');

            // Ouvrir la sortie
            carte.setCase(carte.getPositionPorteY(), carte.getPositionPorteX(), Etiquette.SOL);
            carte.setCase2(carte.getPositionPorteY(), carte.getPositionPorteX(), ' ');

            // Supprimer l'objet de la liste
            carte.supprimerObjet(this);
        }
    }
}