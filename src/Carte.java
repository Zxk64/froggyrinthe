import eko.*;

import java.io.Closeable;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Carte extends ObjetJeu {
    private char[][] grille; // char normal
    private char[][] grilleCharSpe; // char speciaux
    private Etiquette[][] grilleEtiquette; // char avec les etiquettes
    private List<ObjetJeu> objets = new ArrayList<>(); // Liste des objets

    private int largeur;
    private int hauteur;
    private String nomFichier;
    private String nomSalle = "";

    private int positionPorteY;
    private int positionPorteX;

    public Carte(String nomFichier, int largeur, int hauteur) {
        super(nomFichier, 0, 0); // Position (0,0) par défaut pour la carte
        this.largeur = largeur;
        this.hauteur = hauteur;
        this.nomFichier = nomFichier;

        this.grille = new char[hauteur][largeur];
        this.grilleCharSpe = new char[hauteur][largeur];
        this.grilleEtiquette = new Etiquette[hauteur][largeur];
    }

    public void lireCarte() {
        FileInputStream fichier = ouvrirFichierLecture("salles/" + nomFichier);
        Scanner lecteurFichier = new Scanner(fichier);
        String ligne;
        int max = 0;

        while (lecteurFichier.hasNextLine() && max < hauteur) {
            ligne = lecteurFichier.nextLine();
            char[] temp = ligne.toCharArray();

            for (int i = 0; i < largeur; i++) {
                if (i < temp.length) {
                    grille[max][i] = temp[i];
                } else {
                    grille[max][i] = ' ';
                }
            }
            max++;
        }
    }

    public void transformerCarte() {
        for (int y = 0; y < hauteur; y++) {
            for (int x = 0; x < largeur; x++) {
                if (grille[y][x] == '#') {
                    grilleEtiquette[y][x] = Etiquette.MUR;
                    grilleCharSpe[y][x] = '\u2588';
                } else if (grille[y][x] == 'F') {
                    grilleEtiquette[y][x] = Etiquette.ENNEMI;
                    grilleCharSpe[y][x] = '\uEF76';
                } else if (grille[y][x] == 'A') {
                    grilleEtiquette[y][x] = Etiquette.JOUEUR;
                    grilleCharSpe[y][x] = '\uF183';
                } else if (grille[y][x] == 'G') {
                    grilleEtiquette[y][x] = Etiquette.FANTOME;
                    grilleCharSpe[y][x] = '\uEEFE';
                    boolean deplacementVertical = true;
                    Fantome fantome = new Fantome(x, y, this, deplacementVertical);
                    objets.add(fantome);
                } else if (grille[y][x] == 'H') {
                    grilleEtiquette[y][x] = Etiquette.FANTOME;
                    grilleCharSpe[y][x] = '\uEEFE';
                    boolean deplacementVertical = false;
                    Fantome fantome = new Fantome(x, y, this, deplacementVertical);
                    objets.add(fantome);
                } else if (grille[y][x] == 'C') {
                    grilleEtiquette[y][x] = Etiquette.ITEM;
                    grilleCharSpe[y][x] = '\uF084';
                    Cle cle = new Cle(x, y, this);  // 'C' correspond à la Clé
                    objets.add(cle);
                }  else if (grille[y][x] == 'S') {
                    grilleEtiquette[y][x] = Etiquette.SQUELETTE;
                    grilleCharSpe[y][x] = '\uEE15';
                    Squelette squelette = new Squelette(x, y, this);  // 'S' correspond à la Potion
                    objets.add(squelette);
                } else if (grille[y][x] == 'P') {
                    grilleEtiquette[y][x] = Etiquette.POTION;
                    grilleCharSpe[y][x] = '\uF0C3';
                    Potion potion = new Potion(x, y, this);  // 'P' correspond à la Potion
                    objets.add(potion);
                } else if (grille[y][x] == '-') {
                    grilleEtiquette[y][x] = Etiquette.SORTIE;
                    positionPorteY = y;
                    positionPorteX = x;
                    if (grille[0][x] == '-' || grille[hauteur-1][x] == '-') {
                        grilleCharSpe[y][x] = '\u2501';
                    } else if (grille[y][0] == '-' || grille[y][largeur-1] == '-') {
                        grilleCharSpe[y][x] = '\u2503';
                    }
                } else if (grille[y][x] == 'I') {
                    grilleEtiquette[y][x] = Etiquette.ENNEMI;
                    grilleCharSpe[y][x] = '\uF188';
                    boolean deplacementVerticalInitial = true;
                    Insecte insecte = new Insecte(x, y, this);
                    objets.add(insecte);
                } else if (grille[y][x] == ' ') {
                    grilleEtiquette[y][x] = Etiquette.SOL;
                    grilleCharSpe[y][x] = ' ';
                } else if (grille[y][x] == '+') {
                    grilleEtiquette[y][x] = Etiquette.DEBUT;
                    if (grille[0][x] == '+' || grille[hauteur-1][x] == '+') {
                        grilleCharSpe[y][x] = '\u2501';
                    } else if (grille[y][0] == '+' || grille[y][largeur-1] == '+') {
                        grilleCharSpe[y][x] = '\u2503';
                    }
                }
            }
        }
    }

    public ObjetJeu trouverObjet(int x, int y) {
        for (ObjetJeu objet : objets) {
            if (objet.getX() == x && objet.getY() == y) {
                return objet;
            }
        }
        return null;
    }

    public void supprimerObjet(ObjetJeu objet) {
        objets.remove(objet);
    }

    public FileInputStream ouvrirFichierLecture(String nomFichier) {
        FileInputStream fichier = null;
        try {
            fichier = new FileInputStream(nomFichier);
        } catch (FileNotFoundException ex) {
            System.out.println("Erreur d’ouverture de fichier");
        }
        return fichier;
    }

    public void fermerFichier(Closeable fichier) {
        try {
            fichier.close();
        } catch (IOException ex) {
            System.out.println("Erreur de fermeture de fichier");
        }
    }

    public char getCase(int x, int y) {
        if (x >= 0 && x < largeur && y >= 0 && y < hauteur) {
            return grille[y][x];
        }
        return ' ';
    }

    public int getHauteur() {
        return hauteur;
    }

    public int getLargeur() {
        return largeur;
    }

    public Etiquette getEtiquette(int y, int x) {
        if (x >= 0 && x < largeur && y >= 0 && y < hauteur) {
            return grilleEtiquette[y][x];
        }
        return Etiquette.MUR;
    }

    public void setCase(int y, int x, Etiquette valeur) {
        if (x >= 0 && x < largeur && y >= 0 && y < hauteur) {
            grilleEtiquette[y][x] = valeur;
        }
    }

    public void setCase2(int y, int x, char valeur) {
        if (x >= 0 && x < largeur && y >= 0 && y < hauteur) {
            grilleCharSpe[y][x] = valeur;
        }
    }

    public int getPositionPorteX() {
        return positionPorteX;
    }

    public int getPositionPorteY() {
        return positionPorteY;
    }

    public void setNomSalle(String nomSalle) {
        this.nomSalle = nomSalle;
    }

    @Override
    protected void mettreAJour(long deltaTemps) {
    }

    @Override
    protected void dessiner() {
        EKOConsole.afficher(30, 0, nomSalle.replace("_", " "));
        for (int y = 0; y < hauteur; y++) {
            for (int x = 0; x < largeur; x++) {
                int yAffichage = y + 1; // Décalage d'une ligne vers le bas

                if (grilleEtiquette[y][x] == Etiquette.MUR) {
                    EKOConsole.afficher(x, yAffichage, String.valueOf(grilleCharSpe[y][x]), EKOCouleur.GRIS);
                } else if (grilleEtiquette[y][x] == Etiquette.ENNEMI) {
                    EKOConsole.afficher(x, yAffichage, String.valueOf(grilleCharSpe[y][x]), EKOCouleur.RVB(242,125,12));
                } else if (grilleEtiquette[y][x] == Etiquette.SQUELETTE) {
                    EKOConsole.afficher(x, yAffichage, String.valueOf(grilleCharSpe[y][x]), EKOCouleur.GRIS_PALE);
                } else if (grilleEtiquette[y][x] == Etiquette.FANTOME) {
                    EKOConsole.afficher(x, yAffichage, String.valueOf(grilleCharSpe[y][x]), EKOCouleur.BLEU);
                } else if (grilleEtiquette[y][x] == Etiquette.JOUEUR) {
                    EKOConsole.afficher(x, yAffichage, String.valueOf(grilleCharSpe[y][x]), EKOCouleur.ORANGE);
                } else if (grilleEtiquette[y][x] == Etiquette.POTION) {
                    EKOConsole.afficher(x, yAffichage, String.valueOf(grilleCharSpe[y][x]), EKOCouleur.CYAN);
                } else if (grilleEtiquette[y][x] == Etiquette.ITEM) {
                    EKOConsole.afficher(x, yAffichage, String.valueOf(grilleCharSpe[y][x]), EKOCouleur.RVB(255,223,0));
                } else if (grilleEtiquette[y][x] == Etiquette.SOL) {
                    EKOConsole.afficher(x, yAffichage, String.valueOf(grilleCharSpe[y][x]));
                } else if (grilleEtiquette[y][x] == Etiquette.SORTIE) {
                    EKOConsole.afficher(x, yAffichage, String.valueOf(grilleCharSpe[y][x]), EKOCouleur.RVB(255,223,0));
                } else if (grilleEtiquette[y][x] == Etiquette.DEBUT) {
                    EKOConsole.afficher(x, yAffichage, String.valueOf(grilleCharSpe[y][x]), EKOCouleur.GRIS);
                }
            }
        }

        EKOConsole.rendre();
    }
}