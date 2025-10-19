package ex3;

import ex3.Maison;

public class Testmaison {
	public static void main(String[] args) {
	Maison m1 = new Maison("un duplex" , "Tunis",4,210);
	Maison m2 = new Maison("une ville","Nabeul",5);
	
    System.out.println("Masion m1:");
    System.out.println(m1.toChaine());
    System.out.println("Masion m2 : ");
    System.out.println(m2.toChaine());
    m2.setSurface(230);
    System.out.println("\n Apres la modification de m2");
    System.out.print(m2.toChaine());
    System.out.println("\n Prix avec pmc=2100 ");
    System.out.println("Prix m1: " + m1.calculPrix() + " DT");
    System.out.println("Prix m2: " + m2.calculPrix() + " DT");
    System.out.println("\nPrix avec pmc personnalisé");
    System.out.println("Prix m1 (pmc=2500): " + m1.calculPrix(2500) + " DT");
    System.out.println("Prix m2 (pmc=3000): " + m2.calculPrix(3000) + " DT");
    }
}

