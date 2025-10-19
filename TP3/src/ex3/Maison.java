package ex3;

public class Maison {
  
    String type;
    String adr;
    int nbchambre;
    float surface;


    public Maison(String adr, String t, int n) {
        this.adr = adr;
        this.type = t;
        this.nbchambre = n;
        this.surface = 0; 
    }

    public Maison(String a, String t, int n, float s) {
        this.adr = a;
        this.type = t;
        this.nbchambre = n;
        this.surface = s;
    }

    public void setSurface(float s) {
        this.surface = s;
    }

    public float calculPrix(float pmc) {
        return surface * pmc;
    }

    public float calculPrix() {
        return surface * 2100;
    }
    public String toChaine() {
        return "Un " + type + " de " + surface + "m2 à " + adr + " avec " + nbchambre + " chambres.";
    }
    
    
}

