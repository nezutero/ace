package main;

import java.util.Timer;

// import java.awt.TrayIcon;

// import jdk.internal.org.jline.terminal.impl.jna.linux.CLibrary.winsize;
import util.ACX;

/*
 * Nom: Nesterenko
 * Prénom: Dmytro
 * Numéro de groupe: 4
 */

public class Main {

    /**
     * Recherche l'élément cherche dans le tableau trié t
     * 
     * @param target l'élément cherché
     * @param array  le tableau trié
     * @return l'indice de l'élément dans t ou -1 si l'élément n'est pas présent
     */
    public static int rechercheDicho(int target, int[] array) {
        int start = 0;
        int end = array.length - 1;
        int result = -1;
        while (start <= end) {
            int middle = (start + end) / 2;
            if (array[middle] == target) {
                result = middle;
                end = middle - 1;
            } else if (array[middle] > target) {
                end = middle - 1;
            } else {
                start = middle + 1;
            }
        }
        return result;
    }

    public static int recherche(int cherche, int[] t) {
        for (int i = 0; i < t.length; i++) {
            if (t[i] == cherche) {
                return i;
            }
        }
        return -1;
    }

    public static int recherche2(int cherche, int[] t) {
        for (int i = 0; i < t.length; i++) {
            if (t[i] > cherche) {
                return -1;
            }
            if (t[i] == cherche) {
                return i;
            }
        }
        return -1;
    }

    // Les courbes de référence
    // f(x)=x/4500
    public static int refLineaire(int x) {
        // return x / 4500;
        return x / 7142; // 900000 / 126
    }

    // f(x)= log(x)
    // public static int refLogarithmique(int x) {
    // return (int) Math.log(x);
    // }

    // f(x) = a * ln(x), car la recherche dichotomique est en O(log n).
    // Le coefficient 0.05 est choisi expérimentalement pour rapprocher
    // la courbe de référence des temps d'exécution mesurés.
    // Math.max(1, x) évite ln(0).
    // L'arrondi à un entier entraîne une perte de précision.
    public static int refLogarithmique(int x) {
        return (int) Math.round(0.05 * Math.log(Math.max(1, x)));
    }
    
    // f(x) = ax^2 
    // Execution time (y) = 160k µs, Array size (x) = 9k
    // Substitute:
    //    f(x) = ax^2 
    //    160k = a * 9k^2
    //    a = 160k / 9k^2
    //    a = (approx) 0.001955, rounding gives: a = 0.002
    // So, f(x) = 0.002x^2
    public static int refQuadratique(int x) {
        return (int) (0.002 * x * x);
    }

    public static int recherche(String cherche, String[] t) {
        for (int i = 0; i < t.length; i++) {
            if (t[i].compareTo(cherche) == 0) {
                return i;
            }
        }
        return -1;
    }

    public static int rechercheDicho(String cherche, String[] t) {
        int start = 0;
        int end = t.length - 1;

        while (start <= end) {
            int middle = (start + end) / 2;
            int comparaison = t[middle].compareTo(cherche);

            if (comparaison == 0) {
                return middle;
            } else if (comparaison > 0) {
                end = middle - 1;
            } else {
                start = middle + 1;
            }
        }

        return -1;
    }

    public static void tri(String[] t) {
        for (int i = 0; i < t.length - 1; i++) {
            int min = i;
            for (int j = i + 1; j < t.length; j++) {
                if (t[j].compareTo(t[min]) < 0) {
                    min = j;
                }
            }
            String temp = t[i];
            t[i] = t[min];
            t[min] = temp;
        }
    }

    public static void main(String[] args) {
        // String[] fonctions = { "binarySearch" };
        // String[] reference = { "refLogarithmique" };

        // ACX.tracerRecherche(fonctions, reference);

        // String[] dict = ACX.lectureDico("lib/dico.txt");
        String[] smallDict = ACX.lectureDico("lib/petit_dico.txt");
        String[] text = ACX.lectureTexte("lib/germinalExtrait.txt");

        // for (int i = 0; i < text.length; i++) {
        // int result = recherche(text[i], dict);

        // if (result == -1) {
        // System.out.println(text[i] + "*");
        // } else {
        // System.out.println(text[i]);
        // }
        // }

        tri(smallDict);
        System.out.println("--> Sorted");

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        for (int i = 0; i < text.length; i++) {
            int result = rechercheDicho(text[i], smallDict);

            if (result == -1) {
                System.out.println(text[i] + "* ");
            } else {
                System.out.println(text[i] + " ");
            }
        }

        String[] fonctions = { "tri" };
        String[] reference = { "refQuadratique" };
        
        ACX.tracerTriString(fonctions, reference);
    }
}
