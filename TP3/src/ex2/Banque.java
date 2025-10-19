package ex2;

public class Banque {
    public static void main(String[] args) {
        Compte co1 = new Compte();
        Compte co2 = new Compte();
        co1.deposer(1200);
        co2.deposer(500);
        Compte co3 = new Compte();
        co3.deposer(1200);
        System.out.println("Après dépôt:");
        System.out.println("Compte 1 - Solde: " + co1.avoirSolde() + "DT");
        System.out.println("Compte 2 - Solde: " + co2.avoirSolde() + "DT");
        co2.transferer(700, co1);
        System.out.println("\nAprès transfert:");
        System.out.println("Compte 1 - Solde: " + co1.avoirSolde() + "DT");
        System.out.println("Compte 2 - Solde: " + co2.avoirSolde() + "DT");
        if (co1.avoirSolde() < 0) {
            System.out.println("\nLe compte 1 est en rouge! Solde: " + co1.avoirSolde() + "DT");
        }
        if (co2.avoirSolde() < 0) {
            System.out.println("\nLe compte 2 est en rouge! Solde: " + co2.avoirSolde() + "DT");
        }
     Compte[] tab = new Compte[3];
     tab[0] = co1 ; 
     tab[1] = co2 ; 
     tab[2]=  co3 ; 
     for ( int i=0 ; i<tab.length ; i++) {
    	 System.out.println("Compte" + (i+1)+"-Numero:"+tab[i].num +",Solde : "+tab[i].avoirSolde());
     }
    }
}