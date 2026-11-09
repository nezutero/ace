package main;

import static org.junit.Assert.*;
import org.junit.Test;
import java.util.Arrays;
import org.junit.Test;
import util.ACX;

public class MainTest {
    // Pour tester la recherche dichotomique on a besoin de tableaux triés

    @Test
    public void recherche_present() {
        int[] t = { -8, 2, 4, 10 };
        int resultatRecherche = Main.binarySearch(-8, t);
        assertEquals(0, resultatRecherche);
    }

    @Test
    public void recherche_doublons() {
        int[] t = { -8, -8, 2, 4, 10 };
        int resultatRecherche = Main.binarySearch(-8, t);
        assertEquals(0, resultatRecherche);
    }

    @Test
    public void recherche_vide() {
        int[] t = {};
        int resultatRecherche = Main.binarySearch(-8, t);
        assertEquals(-1, resultatRecherche);
    }

    @Test
    public void recherche_tailleUnAbsent() {
        int[] t = { -3 };
        int resultatRecherche = Main.binarySearch(-8, t);
        assertEquals(-1, resultatRecherche);
    }

    @Test
    public void recherche_tailleUnPresent() {
        int[] t = { -8 };
        int resultatRecherche = Main.binarySearch(-8, t);
        assertEquals(0, resultatRecherche);
    }

    @Test
    public void recherche_dernierSeul() {
        int[] t = { -20, -19, -15, -10, -8 };
        int resultatRecherche = Main.binarySearch(-8, t);
        assertEquals(4, resultatRecherche);
    }

    @Test
    public void recherche_aleatoire() {
        for (int i = 0; i < 1000; i++) {
            int n = ACX.genererEntierAleatoire(0, 20);
            int[] t = ACX.genererTableauAleatoire(n, 0, 10);
            int cherche = ACX.genererEntierAleatoire(0, 10);

            int resultatRecherche = Main.binarySearch(cherche, t);

            if (resultatRecherche == -1) {
                for (int j = 0; j < t.length; j++) {
                    assertNotEquals(cherche, t[j]);
                }
            } else {
                assertEquals(cherche, t[resultatRecherche]);
                for (int j = 0; j < resultatRecherche; j++) {
                    assertNotEquals(cherche, t[j]);
                }
            }
        }
    }

    @Test
    public void recherche_commeRecherche() {
        for (int i = 0; i < 1000; i++) {
            int n = ACX.genererEntierAleatoire(0, 20);
            int[] t = ACX.genererTableauAleatoire(n, 0, 10);
            Arrays.sort(t);
            int cherche = ACX.genererEntierAleatoire(0, 10);

            int resultat1 = Main.binarySearch(cherche, t);
            int resultat2 = Main.binarySearch(cherche, t);

            assertEquals(resultat1, resultat2);
        }
    }
}
