package main;

import util.ACX;

/*
 * Nom:
 * Prénom:
 * Numéro de groupe:
 */

public class Main {

	/**
	 * Corrige un texte texte par rapport à un tableau de mots acceptables dico
	 * 
	 * @param texte le texte à corriger
	 * @param dico  le tableau contenant tous les mots acceptables
	 * @return un tableau de même longueur que texte contenant true, à la case i, si
	 *         le mot texte[i] figure dans dico et contenant false
	 *         sinon.
	 */
	public static boolean[] corriger(String[] texte, String[] dico) {
		return new boolean[0]; // TODO À modifier
	}

	/**
	 * Corrige un texte texte par rapport au dictionnaire du français courant
	 * 
	 * @param texte le texte à corriger
	 * @return un tableau de même longueur que texte contenant true, à la case i, si
	 *         le mot texte[i] est correctement orthographié et contenant false
	 *         sinon.
	 */
	public static boolean[] corrigerDico(String[] texte) {
		return new boolean[0]; // TODO À modifier
	}

	public static void main(String[] args) {
		// TODO Tester vos fonctions avant d'utiliser l'interface graphique
		// ACX.interfaceCorrection("corrigerDico");
	}
}
