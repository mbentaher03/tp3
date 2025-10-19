package ex1;
public class Calcul {
    public static void main(String[] args) {
        Entier.valeur++;
        System.out.println("Après premier incrément: " + Entier.valeur)
        Entier.absolu(-5);
        Entier.comparer(10, 5);
        
        Entier e = new Entier();
        e.absolu(3);
        e.comparer(7, 7);
        
        System.out.println("Factoriel de 4: " + Entier.factoriel(4));
        Entier.premier(11);
    }
}