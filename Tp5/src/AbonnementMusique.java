package abonnements;

public class AbonnementMusique extends Abonnement implements Reducible {

	private int nbPlaylists;
	private boolean optionOffline;

	public AbonnementMusique(String nom, double prixBase, int nbProfils,
			int nbPlaylists, boolean optionOffline) {

		super(nom, prixBase, nbProfils);
		this.nbPlaylists = nbPlaylists;
		this.optionOffline = optionOffline;
	}

	@Override
	public double CoutMensuel() {
		double total = getprixBase();

		if (optionOffline) {
			total = total + 15;
		}

		return total;
	}

	@Override
	public double ScoreSatisfaction() {

		double score = 50;

		if (nbPlaylists > 20) {
			score = score + 20;
		}

		if (optionOffline) {
			score = score + 20;
		}

		if (getnbProfils() > 1) {
			score = score + 10;
		}

		if (score > 100) {
			score = 100;
		}

		return score;
	}
	@Override
	public double AppliquerReduction(double pourcentage) {

		if (EstEligibleReduction(pourcentage)) {
			return CoutMensuel() - (CoutMensuel() * pourcentage / 100);
		}

		return CoutMensuel();
	}

	@Override
	public boolean EstEligibleReduction(double pourcentage) {

		if (pourcentage <= 30) {
			return true;
		}

		return false;
	}
}