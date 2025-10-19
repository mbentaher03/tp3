package ex2;

 class Compte {
	public int num ; 
	private double solde ; 
	public static int compteur = 0 ; 
	
public Compte () {
	compteur ++ ;
	this.num = compteur ;
	solde = 0 ; 
}
public Compte ( double solde ) {
	this(); 
	this.solde=solde ; 
}
public void deposer(float m) {
    solde += m;
}

public void retirer(float m) {
    solde -= m;
}

public double avoirSolde() {
    return solde;
}

public void transferer(float m, Compte c) {
    this.retirer(m);
    c.deposer(m);
}
}