import eko.*;

public class Potion extends Item implements Collisionnable{

    private final Carte carte;

    protected Potion(int x, int y, Carte carte) {
        super("Potion", x, y, Etiquette.POTION);
        this.carte = carte;
    }

    @Override
    public void gererCollisionAvec(ObjetJeu autre) {
        if (autre instanceof Personnage) {
            // Jouer le son
            EKOSon sonPotion = EKOAudio.charger("musiques/potion.wav");
            EKOAudio.jouer(sonPotion, false);

            // Supprimer la potion de la carte
            carte.setCase(position.y, position.x, Etiquette.SOL);
            carte.setCase2(position.y, position.x, ' ');
            carte.supprimerObjet(this);

            // Augmenter les points de vie sans dépasser le maximum
            Personnage joueur = (Personnage) autre;
            joueur.setPointVie(Math.min(joueur.getPointVie() + 1, joueur.pointVieMax));
        }
    }
}
