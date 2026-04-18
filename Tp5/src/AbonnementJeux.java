package abonnements;

public class AbonnementJeux extends Abonnement {

	private int nbJeuxInclus;
	private int heuresJeuParMois;

	public AbonnementJeux(String nom, double prixBase, int nbProfils,
			int nbJeuxInclus, int heuresJeuParMois) {

		super(nom, prixBase, nbProfils);
		this.nbJeuxInclus = nbJeuxInclus;
		this.heuresJeuParMois = heuresJeuParMois;
	}

	@Override
	public double CoutMensuel() {

		double total = getprixBase();

		if (nbJeuxInclus > 50) {
			total = total + 25;
		}

		if (heuresJeuParMois > 40) {
			total = total + 15;
		}

		return total;
	}

	@Override
	public double ScoreSatisfaction() {

		double score = 40;

		if (nbJeuxInclus >= 30) {
			score = score + 20;
		}

		if (heuresJeuParMois >= 20) {
			score = score + 20;
		}

		if (getnbProfils() >= 2) {
			score = score + 10;
		}

		if (score > 100) {
			score = 100;
		}

		return score;
	}
}