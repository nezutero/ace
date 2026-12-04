package main;

import static org.junit.Assert.*;
import org.junit.Test;

public class CorrecteurTest {

	// A compléter par VOS tests sur TOUTES les fonctions y compris les fonctions
	// intermédiaires !!

	@Test
	public void test1() {
		String[] t1 = { "toiture", "hhh" };
		String[] d1 = { "toiture" };
		boolean[] ct = Main.corriger(t1, d1);
		assertTrue(ct[0]);
		assertFalse(ct[1]);
	}

	@Test
	public void test2() {
		String[] t1 = { "je", "cherche", "hhh" };
		boolean[] ct = Main.corrigerDico(t1);
		assertTrue(ct[0]);
		assertTrue(ct[1]);
		assertFalse(ct[2]);
	}

}
