import eko.*;

public class Personnage extends ObjetJeu implements Collisionnable {
    private int positionY;
    private int positionX;
    final int pointVieMax = 5;
    private int pointVie = 5;
    private boolean avoirCle = false;
    private boolean traverserSortie = false;
    private Carte carte;

    protected Personnage(String nom, int x, int y, Carte carte) {
        super("Personnage", x, y, Etiquette.JOUEUR);
        this.carte = carte;
        this.positionX = x;
        this.positionY = y;
    }

    private boolean peutSeDeplacer(int x, int y) {
        if (x < 0 || x >= carte.getLargeur() || y < 0 || y >= carte.getHauteur()) {
            return false;
        }
        if (carte.getEtiquette(y, x) == Etiquette.SORTIE) {
            return avoirCle;  // Seulement si on a la clé
        }
        return carte.getEtiquette(y, x) != Etiquette.MUR
                && carte.getEtiquette(y, x) != Etiquette.DEBUT;
    }

    @Override
    public void gererCollisionAvec(ObjetJeu autre) {
        // La gestion des collisions est déléguée aux autres objets (ex. Cle, Fantome)
    }

    @Override
    protected void mettreAJour(long deltaTemps) {
        int nouveauX = positionX;
        int nouveauY = positionY;
        boolean deplacement = false;

        if (EKOTouche.A.estEnfoncee() && peutSeDeplacer(positionX - 1, positionY)) {
            nouveauX = positionX - 1;
            deplacement = true;
        } else if (EKOTouche.D.estEnfoncee() && peutSeDeplacer(positionX + 1, positionY)) {
            nouveauX = positionX + 1;
            deplacement = true;
        } else if (EKOTouche.W.estEnfoncee() && peutSeDeplacer(positionX, positionY - 1)) {
            nouveauY = positionY - 1;
            deplacement = true;
        } else if (EKOTouche.S.estEnfoncee() && peutSeDeplacer(positionX, positionY + 1)) {
            nouveauY = positionY + 1;
            deplacement = true;
        }

        // Gérer les collisions avec les ennemis
        if (carte.getEtiquette(nouveauY, nouveauX) == Etiquette.ENNEMI || carte.getEtiquette(nouveauY, nouveauX) == Etiquette.FANTOME || carte.getEtiquette(nouveauY, nouveauX) == Etiquette.SQUELETTE) {
            EKOSon sonCollision = EKOAudio.charger("musiques/aie.wav");
            EKOAudio.jouer(sonCollision, false);

            pointVie--;
        }

        // Gérer les collisions avec les items (clé)
        if (carte.getEtiquette(nouveauY, nouveauX) == Etiquette.ITEM ||
                carte.getEtiquette(nouveauY, nouveauX) == Etiquette.POTION) {  // Ajoutez cette condition
            ObjetJeu item = carte.trouverObjet(nouveauX, nouveauY);
            if (item instanceof Collisionnable) {
                ((Collisionnable) item).gererCollisionAvec(this);
            }
        }

        // Vérifier si le personnage traverse la sortie
        if (avoirCle && nouveauX == carte.getPositionPorteX() && nouveauY == carte.getPositionPorteY()) {
            traverserSortie = true;
        }

        if (deplacement) {
            carte.setCase(positionY, positionX, Etiquette.SOL);
            carte.setCase2(positionY, positionX, ' ');

            positionX = nouveauX;
            positionY = nouveauY;

            carte.setCase(positionY, positionX, Etiquette.JOUEUR);
            carte.setCase2(positionY, positionX, '\uF183');
        }
    }

    public int getPointVie() {
        return pointVie;
    }

    public void setPointVie(int i) {
        this.pointVie = i;
    }

    public boolean getAvoirCle() {
        return avoirCle;
    }

    public void setAvoirCle(boolean avoirCle) {
        this.avoirCle = avoirCle;
    }

    public boolean getTraverserSortie() {
        return traverserSortie;
    }

    @Override
    protected void dessiner() {
        for (int i = 0; i < pointVie; i++) {
            EKOConsole.afficher(i, 0, String.valueOf('\uEC04'), EKOCouleur.ROUGE);
        }
        for (int i = 0; i < pointVieMax; i++) {
            EKOConsole.afficher(i, 0, String.valueOf('\uF08A'), EKOCouleur.ROUGE);
        }
    }
}