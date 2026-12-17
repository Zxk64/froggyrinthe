import eko.*;

import java.io.Closeable;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    private static final int TPS = 30;
    private static final long MS_PAR_TRAME = 1000 / TPS;

    public static void main(String[] args) {
        final int X = 37;
        final int Y = 13;
        final int tailleCarteX = 35;
        final int tailleCarteY = 11;

        EKO.initialiser("FROGGYRINTHE", X, Y);
        Intro(X, Y);
        jouerMusiqueBoucle();

        Carte salle1 = new Carte("Salle_1.txt", tailleCarteX, tailleCarteY);
        Carte salle2 = new Carte("Salle_2.txt", tailleCarteX, tailleCarteY);
        Carte salle3 = new Carte("Salle_3.txt", tailleCarteX, tailleCarteY);
        Carte salle4 = new Carte("Salle_4.txt", tailleCarteX, tailleCarteY);
        salle1.lireCarte();
        salle1.transformerCarte();

        int startX = 0, startY = 0;
        for (int y = 0; y < salle1.getHauteur(); y++) {
            for (int x = 0; x < salle1.getLargeur(); x++) {
                if (salle1.getEtiquette(y, x) == Etiquette.JOUEUR) {
                    startX = x;
                    startY = y;
                    break;
                }
            }
        }

        Personnage joueur = new Personnage("Joueur", startX, startY, salle1);
        GestionnaireObjetsJeu gestionnaire = GestionnaireObjetsJeu.obtenir();

        long tempsAttente;
        long maintenant;
        long deltaTemps;
        long dernierTemps = System.nanoTime();


        //Salle 1
        while (joueur.getPointVie() != 0 && joueur.getTraverserSortie() == false) {
            salle1.setNomSalle("Salle_1");
            maintenant = System.nanoTime();
            deltaTemps = maintenant - dernierTemps;
            dernierTemps = maintenant;

            GestionnaireObjetsJeu.obtenir().mettreAJour(deltaTemps / 1_000_000);
            GestionnaireObjetsJeu.obtenir().dessiner();

            tempsAttente = MS_PAR_TRAME - (System.nanoTime() - dernierTemps) / 1_000_000;
            if (tempsAttente > 0) {
                EKO.attendre(tempsAttente);
            }
        }

        if (joueur.getPointVie() == 0){
            GameOver(X, Y);
        }


        //Salle 2
        if (joueur.getTraverserSortie()) {
            salle2.setNomSalle("Salle_2");
            salle1.detruire();
            joueur.detruire();

            EKOConsole.effacer();
            EKOConsole.rendre();

            salle2.lireCarte();
            salle2.transformerCarte();

            startX = 0;
            startY = 0;
            for (int y = 0; y < salle2.getHauteur(); y++) {
                for (int x = 0; x < salle2.getLargeur(); x++) {
                    if (salle2.getEtiquette(y, x) == Etiquette.JOUEUR) {
                        startX = x;
                        startY = y;
                        break;
                    }
                }
            }

            Personnage joueur2 = new Personnage("Joueur", startX, startY, salle2);

            while (joueur2.getPointVie() != 0 && joueur2.getTraverserSortie() == false) {
                maintenant = System.nanoTime();
                deltaTemps = maintenant - dernierTemps;
                dernierTemps = maintenant;

                gestionnaire.mettreAJour(deltaTemps / 1_000_000);
                gestionnaire.dessiner();

                tempsAttente = MS_PAR_TRAME - (System.nanoTime() - dernierTemps) / 1_000_000;
                if (tempsAttente > 0) {
                    EKO.attendre(tempsAttente);
                }
            }

            if (joueur2.getPointVie() == 0){
                GameOver(X, Y);
            }


            //Salle 3
            if (joueur2.getTraverserSortie()) {
                salle3.setNomSalle("Salle_3");
                salle2.detruire();
                joueur2.detruire();

                EKOConsole.effacer();
                EKOConsole.rendre();

                salle3.lireCarte();
                salle3.transformerCarte();

                startX = 0;
                startY = 0;
                for (int y = 0; y < salle3.getHauteur(); y++) {
                    for (int x = 0; x < salle3.getLargeur(); x++) {
                        if (salle3.getEtiquette(y, x) == Etiquette.JOUEUR) {
                            startX = x;
                            startY = y;
                            break;
                        }
                    }
                }

                Personnage joueur3 = new Personnage("Joueur", startX, startY, salle3);

                while (joueur3.getPointVie() != 0 && !joueur3.getTraverserSortie()) {
                    maintenant = System.nanoTime();
                    deltaTemps = maintenant - dernierTemps;
                    dernierTemps = maintenant;

                    gestionnaire.mettreAJour(deltaTemps / 1_000_000);
                    gestionnaire.dessiner();

                    tempsAttente = MS_PAR_TRAME - (System.nanoTime() - dernierTemps) / 1_000_000;
                    if (tempsAttente > 0) {
                        EKO.attendre(tempsAttente);
                    }
                }

                if (joueur3.getPointVie() == 0){
                    GameOver(X, Y);
                }


                //Salle 4
                if (joueur3.getTraverserSortie()) {
                    salle4.setNomSalle("Salle_4");
                    salle3.detruire();
                    joueur3.detruire();

                    EKOConsole.effacer();
                    EKOConsole.rendre();

                    salle4.lireCarte();
                    salle4.transformerCarte();

                    startX = 0;
                    startY = 0;
                    for (int y = 0; y < salle4.getHauteur(); y++) {
                        for (int x = 0; x < salle4.getLargeur(); x++) {
                            if (salle4.getEtiquette(y, x) == Etiquette.JOUEUR) {
                                startX = x;
                                startY = y;
                                break;
                            }
                        }
                    }

                    Personnage joueur4 = new Personnage("Joueur", startX, startY, salle4);

                    while (joueur4.getPointVie() != 0 && !joueur4.getTraverserSortie()) {
                        maintenant = System.nanoTime();
                        deltaTemps = maintenant - dernierTemps;
                        dernierTemps = maintenant;

                        gestionnaire.mettreAJour(deltaTemps / 1_000_000);
                        gestionnaire.dessiner();

                        tempsAttente = MS_PAR_TRAME - (System.nanoTime() - dernierTemps) / 1_000_000;
                        if (tempsAttente > 0) {
                            EKO.attendre(tempsAttente);
                        }
                    }

                    // Gestion de la fin de partie après la salle 4
                    salle4.detruire();
                    joueur4.detruire();
                    EKOConsole.effacer();
                    EKOConsole.rendre();

                    if (joueur4.getPointVie() == 0) {
                        GameOver(X, Y);
                    } else {
                        GGBG(X, Y); // Afficher l'écran de victoire seulement si le joueur a survécu
                    }
                }

            }
        }
    }


    private static void Intro(int x, int y){
        String nomIntro = "Zakaria Benmerabet";
        final int MAXRGB = 255;
        for(int i = 0; i<=MAXRGB; i++){
            EKOConsole.afficher((x-nomIntro.length())/2, y/2, nomIntro, EKOCouleur.RVB(MAXRGB,MAXRGB,MAXRGB, i));
            EKOConsole.rendre();
            EKO.attendre(40);

            if (EKOTouche.ESPACE.estEnfoncee()) {
                break;
            }
        }
        EKOConsole.effacer();
        EKOConsole.rendre();

        String logoGrenouille = "    @..@  \n" +
                "   (----) \n" +
                "  ( >__< )\n" +
                "  ^^ ~~ ^^\n";
        String nomJeu = "FROGGYRINTHE";
        for (int i = 0; i<= MAXRGB; i++){
            EKOConsole.afficher((x-nomJeu.length())/2, y/2 - 2, logoGrenouille, EKOCouleur.RVB(MAXRGB,MAXRGB,MAXRGB, i));
            EKOConsole.afficher((x-nomJeu.length())/2, y/2 + 2, nomJeu, EKOCouleur.RVB(0,MAXRGB,0, i));
            EKOConsole.rendre();
            EKO.attendre(40);

            if (EKOTouche.ESPACE.estEnfoncee()) {
                break;
            }
        }
        EKOConsole.effacer();
        EKOConsole.rendre();
    }

    private static void GameOver(int x, int y){
        EKOConsole.effacer();
        EKOConsole.rendre();
        String perdu = "Vous avez perdu";
        final int MAXRGB = 255;
        for(int i = 0; i<=MAXRGB; i++){
            EKOConsole.afficher((x-perdu.length())/2, y/2, perdu, EKOCouleur.RVB(MAXRGB,MAXRGB,MAXRGB, i));
            EKOConsole.rendre();
            EKO.attendre(40);

            if (EKOTouche.ESPACE.estEnfoncee()) {
                break;
            }
        }
    }

    private static void GGBG(int x, int y){
        EKOConsole.effacer();
        EKOConsole.rendre();
        String perdu = "Vous avez gagné !";
        final int MAXRGB = 255;
        for(int i = 0; i<=MAXRGB; i++){
            EKOConsole.afficher((x-perdu.length())/2, y/2, perdu, EKOCouleur.RVB(MAXRGB,MAXRGB,MAXRGB, i));
            EKOConsole.rendre();
            EKO.attendre(40);

            if (EKOTouche.ESPACE.estEnfoncee()) {
                break;
            }
        }
    }

    private static void jouerMusiqueBoucle(){
        EKOSon musiqueFond = EKOAudio.charger("musiques/musiqueBoucle.wav");
        EKOAudio.jouer(musiqueFond, true);
    }

}