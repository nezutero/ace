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
        int resultatRecherche = Main.rechercheDicho(-8, t);
        assertEquals(0, resultatRecherche);
    }

    @Test
    public void recherche_doublons() {
        int[] t = { -8, -8, 2, 4, 10 };
        int resultatRecherche = Main.rechercheDicho(-8, t);
        assertEquals(0, resultatRecherche);
    }

    @Test
    public void recherche_vide() {
        int[] t = {};
        int resultatRecherche = Main.rechercheDicho(-8, t);
        assertEquals(-1, resultatRecherche);
    }

    @Test
    public void recherche_tailleUnAbsent() {
        int[] t = { -3 };
        int resultatRecherche = Main.rechercheDicho(-8, t);
        assertEquals(-1, resultatRecherche);
    }

    @Test
    public void recherche_tailleUnPresent() {
        int[] t = { -8 };
        int resultatRecherche = Main.rechercheDicho(-8, t);
        assertEquals(0, resultatRecherche);
    }

    @Test
    public void recherche_dernierSeul() {
        int[] t = { -20, -19, -15, -10, -8 };
        int resultatRecherche = Main.rechercheDicho(-8, t);
        assertEquals(4, resultatRecherche);
    }

    @Test
    public void recherche_aleatoire() {
        for (int i = 0; i < 1000; i++) {
            int n = ACX.genererEntierAleatoire(0, 20);
            int[] t = ACX.genererTableauAleatoire(n, 0, 10);
            Arrays.sort(t);
            int cherche = ACX.genererEntierAleatoire(0, 10);

            int resultatRecherche = Main.rechercheDicho(cherche, t);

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

            int resultat1 = Main.rechercheDicho(cherche, t);
            int resultat2 = Main.rechercheDicho(cherche, t);

            assertEquals(resultat1, resultat2);
        }
    }

    @Test
    public void rechercheString() {
        String[] t = { "apple", "banana", "cherry" };

        assertEquals(0, Main.recherche("apple", t));
        assertEquals(1, Main.recherche("banana", t));
        assertEquals(2, Main.recherche("cherry", t));
        assertEquals(-1, Main.recherche("orange", t));
    }

    @Test
    public void rechercheDichoString() {
        String[] t = { "apple", "banana", "cherry" };

        assertEquals(0, Main.rechercheDicho("apple", t));
        assertEquals(1, Main.rechercheDicho("banana", t));
        assertEquals(2, Main.rechercheDicho("cherry", t));
        assertEquals(-1, Main.rechercheDicho("orange", t));
    }

    @Test
    public void triString() {
        String[] t = { "chat", "zebre", "arbre", "chien", "banane" };
        String[] attendu = { "arbre", "banane", "chat", "chien", "zebre" };

        Main.tri(t);
        assertArrayEquals(attendu, t);
    }
}
