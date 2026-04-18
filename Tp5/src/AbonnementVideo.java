package abonnements;

public class AbonnementVideo extends Abonnement implements Reducible {

	private boolean optionHD;
	private boolean option4K;

	public AbonnementVideo(String nom, double prixBase, int nbProfils,
			boolean optionHD, boolean option4K) {

		super(nom, prixBase, nbProfils);
		this.optionHD = optionHD;
		this.option4K = option4K;
	}

	@Override
	public double CoutMensuel() {

		double total = getprixBase();

		if (optionHD) {
			total = total + 10;
		}

		if (option4K) {
			total = total + 20;
		}

		return total;
	}

	@Override
	public double ScoreSatisfaction() {

		double score = 60;

		if (optionHD) {
			score = score + 10;
		}

		if (option4K) {
			score = score + 20;
		}

		if (getnbProfils() >= 4) {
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