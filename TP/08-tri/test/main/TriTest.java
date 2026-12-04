package main;

import static org.junit.Assert.*;
import org.junit.Test;

public class TriTest {

	// On DOIT utiliser 2 tableaux différents pour tester le résultat de la fonction
	// de tri car la fonction de tri modifie le tableau passé en argument.

	@Test
	public void test1() {
		int[] t1 = { 20, 10 };
		int[] t1trie = { 10, 20 };

		Main.tri(t1);
		assertArrayEquals(t1trie, t1);
	}

	// A compléter par VOS tests sur TOUTES les fonctions y compris les fonctions
	// intermédiaires!!

}
