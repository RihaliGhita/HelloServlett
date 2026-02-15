package ex4.metier;

public class Imc {
	 private double taille;
	    private double poids;

	    // constructeur
	    public Imc(double taille, double poids) {
	        this.taille = taille;
	        this.poids = poids;
	    }

	    // méthode de calcul
	    public double calcul() {
	        return poids / (taille * taille);
	        }
	    
	    /* 
	     * L’objet de la classe Imc est déclaré dans la servlet, à l’intérieur de la méthode doPost(),seulement dans la méthode qui traite la requête.
	     * L’objet est construit dans la méthode : doPost()
	     * La portée de l’objet est : locale à la méthode doPost()
	    */

}
