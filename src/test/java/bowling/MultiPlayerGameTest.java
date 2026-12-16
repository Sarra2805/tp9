package bowling;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MultiPlayerGameTest {
    private PartieMultiJoueurs partie;

	@BeforeEach
	void setUp() {
		partie = new PartieMultiJoueurs();
	}


	@Test
	void exempleDeLEnonce() {
		String[] joueurs = { "Pierre", "Paul" };
		assertEquals("Prochain tir : joueur Pierre, tour n° 1, boule n° 1", partie.demarreNouvellePartie(joueurs));
		assertEquals("Prochain tir : joueur Pierre, tour n° 1, boule n° 2", partie.enregistreLancer(5));
		assertEquals("Prochain tir : joueur Paul, tour n° 1, boule n° 1", partie.enregistreLancer(3));
		assertEquals("Prochain tir : joueur Pierre, tour n° 2, boule n° 1", partie.enregistreLancer(10));
		assertEquals("Prochain tir : joueur Pierre, tour n° 2, boule n° 2", partie.enregistreLancer(7));
		assertEquals("Prochain tir : joueur Paul, tour n° 2, boule n° 1", partie.enregistreLancer(3));
		assertEquals(18, partie.scorePour("Pierre"));
		assertEquals(10, partie.scorePour("Paul"));
	}

	@Test
	void joueurInconnu() {
		partie.demarreNouvellePartie(new String[] { "Pierre", "Paul" });
		assertThrows(IllegalArgumentException.class, () -> partie.scorePour("Jacques"));
	}

    
	@Test
	void scoreAvantDemarrage() {
		assertThrows(IllegalArgumentException.class, () -> partie.scorePour("Pierre"));
	}

	@Test
	void tableauNull() {
		assertThrows(IllegalArgumentException.class, () -> partie.demarreNouvellePartie(null));
	}

	@Test
	void tableauVide() {
		assertThrows(IllegalArgumentException.class, () -> partie.demarreNouvellePartie(new String[0]));
	}

	@Test
	void lancerAvantDemarrage() {
		assertThrows(IllegalStateException.class, () -> partie.enregistreLancer(5));
	}

	@Test
	void partieCompleteDeuxJoueurs() {
		partie.demarreNouvellePartie(new String[] { "Pierre", "Paul" });
		String message = "";
		// 10 tours x 2 boules x 2 joueurs, 1 quille à chaque lancer
		for (int i = 0; i < 40; i++) {
			message = partie.enregistreLancer(1);
		}
		assertEquals("Partie terminée", message);
		assertEquals(20, partie.scorePour("Pierre"));
		assertEquals(20, partie.scorePour("Paul"));
		// On ne peut plus lancer après la fin
		assertThrows(IllegalStateException.class, () -> partie.enregistreLancer(1));
	}

	@Test
	void partieParfaiteUnJoueur() {
		partie.demarreNouvellePartie(new String[] { "Pierre" });
		// Strikes : le joueur rejoue tout de suite au tour suivant
		assertEquals("Prochain tir : joueur Pierre, tour n° 2, boule n° 1", partie.enregistreLancer(10));
		for (int i = 0; i < 10; i++) {
			partie.enregistreLancer(10);
		}
		assertEquals("Partie terminée", partie.enregistreLancer(10));
		assertEquals(300, partie.scorePour("Pierre"));
	}

	@Test
	void nouvellePartieRemetAZero() {
		partie.demarreNouvellePartie(new String[] { "Pierre" });
		partie.enregistreLancer(7);
		assertEquals("Prochain tir : joueur Jean, tour n° 1, boule n° 1",
			partie.demarreNouvellePartie(new String[] { "Jean" }));
		assertEquals(0, partie.scorePour("Jean"));
		assertThrows(IllegalArgumentException.class, () -> partie.scorePour("Pierre"));
	}
}
