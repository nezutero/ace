package main;

import java.awt.TrayIcon;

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
    public static int binarySearch(int target, int[] array) {
        int start = 0;
        int end = array.length - 1;
        while (start <= end) {
            int middle = (start + end) / 2;
            if (array[middle] == target) {
                return middle;
            } else if (array[middle] > target) {
                end = middle - 1;
            } else {
                start = middle + 1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {

    }
}
