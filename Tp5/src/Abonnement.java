package abonnements;

public abstract class Abonnement {
	private String nom ;
	private double prixBase ;
	private int nbProfils ;
	public Abonnement(String nom,double prixBase ,int nbProfils) {
		this.nom=nom;
		if(prixBase <= 0) {
			prixBase=1;
		}else {
			this.prixBase =prixBase ;
		}
		if(nbProfils <= 0) {
			nbProfils=1;
		}else {
			this.nbProfils =nbProfils;
		}
	
	}
	public String getnom() {
        return nom;
    }
	public double getprixBase() {
        return prixBase;
    }
	public int getnbProfils() {
        return nbProfils;
    }
	public void setnom(String nom) {
		   this.nom = nom;
	   }
	public void setprixBase(double prixBase) {
		   this.prixBase = prixBase;
	   }
	public void setnbProfils(int nbProfils) {
		   this.nbProfils = nbProfils;
	   }
	public boolean estPartageFamilial() {
		if(nbProfils >= 3) {
			return true ;	
		}else {
			return false;
		}
	}
	public void afficher() {
	       System.out.println("Nom : " + nom +
	                          ", prixBase : " + prixBase +
	                          ", nbProfils : " + nbProfils);
	       System.out.println("Statu du Partagefamilial: " + estPartageFamilial());
	   }
	public abstract double CoutMensuel() ;
	public abstract double ScoreSatisfaction() ;
}
