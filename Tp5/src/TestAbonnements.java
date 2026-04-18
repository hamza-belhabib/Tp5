package abonnements;

public class TestAbonnements {

	public static void main(String[] args) {

		Abonnement table[] = new Abonnement[3];

		table[0] = new AbonnementVideo("YouTube Premium", 70, 6, true, true);
		
		table[1] = new AbonnementMusique("Spotify", 50, 2, 30, true);
		
		table[2] = new AbonnementJeux("Xbox Game Pass", 150, 4, 60, 47);

		for (int i = 0; i < table.length; i++) {

			table[i].afficher();

			System.out.println("Cout Mensuel : " + table[i].CoutMensuel());

			System.out.println("Score Satisfaction : "
					+ table[i].ScoreSatisfaction());

			System.out.println("**********************************");
		}

		Reducible tablered[] = new Reducible[2];

		tablered[0] = (Reducible) table[0];
		tablered[1] = (Reducible) table[1];

		for (int i = 0; i < tablered.length; i++) {

			System.out.println("Reduction 20% : "
					+ tablered[i].AppliquerReduction(20));

			System.out.println("Reduction 50% : "
					+ tablered[i].AppliquerReduction(50));

			System.out.println("------------------");
		}
	}
}