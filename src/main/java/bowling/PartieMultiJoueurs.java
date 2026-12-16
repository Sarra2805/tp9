package bowling;

/**
 * Partie de bowling pour plusieurs joueurs.
 * Chaque joueur a sa propre PartieMonoJoueur, et les joueurs jouent chacun leur tour.
 */
public class PartieMultiJoueurs implements IPartieMultiJoueurs {

	private String[] noms;              // les noms des joueurs
	private PartieMonoJoueur[] parties; // une partie par joueur (même indice que noms)
	private int joueurCourant;          // indice du joueur qui doit lancer


	@Override
	public String demarreNouvellePartie(String[] nomsDesJoueurs) throws IllegalArgumentException {
		if (nomsDesJoueurs == null || nomsDesJoueurs.length == 0) {
			throw new IllegalArgumentException("Il faut au moins un joueur");
		}
		noms = nomsDesJoueurs;
		parties = new PartieMonoJoueur[noms.length];
		for (int i = 0; i < noms.length; i++) {
			parties[i] = new PartieMonoJoueur();
		}
		joueurCourant = 0;
		return prochainTir();
	}

	@Override
	public String enregistreLancer(int nombreDeQuillesAbattues) throws IllegalStateException {
		if (parties == null) {
			throw new IllegalStateException("La partie n'est pas démarrée");
		}
		if (parties[joueurCourant].estTerminee()) {
			throw new IllegalStateException("La partie est terminée");
		}

		boolean continueSonTour = parties[joueurCourant].enregistreLancer(nombreDeQuillesAbattues);
		if (!continueSonTour) {
			// Le tour de ce joueur est fini : on passe au joueur suivant
			joueurCourant = (joueurCourant + 1) % noms.length;
		}

		// Tous les joueurs ont le même nombre de tours :
		// si le prochain joueur a fini, tout le monde a fini
		if (parties[joueurCourant].estTerminee()) {
			return "Partie terminée";
		}
		return prochainTir();
	}

	@Override
	public int scorePour(String nomDuJoueur) throws IllegalArgumentException {
		if (noms != null) {
			for (int i = 0; i < noms.length; i++) {
				if (noms[i].equals(nomDuJoueur)) {
					return parties[i].score();
				}
			}
		}
		throw new IllegalArgumentException("Joueur inconnu");
	}

	/**
	 * @return le message indiquant qui doit lancer, à quel tour et quelle boule
	 */
	private String prochainTir() {
		PartieMonoJoueur p = parties[joueurCourant];
		return "Prochain tir : joueur " + noms[joueurCourant]
			+ ", tour n° " + p.numeroTourCourant()
			+ ", boule n° " + p.numeroProchainLancer();
	}
}
