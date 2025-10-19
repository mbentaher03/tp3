package ex1;
class Entier {
	 static int valeur = 0;
 public static int factoriel(int n) {
        if(n == 1) {
            return 1;
        }
        else{
            int result = 1;
            for(int i = 1; i <= n; i++) {
                result *= i;
            }
            return result;
        }
    }
    
 public static void absolu(int n) {
       if(n < 0) {
            System.out.println(n*(-1));
        } else {
            System.out.println(n);
        }
    }
    
  public static void comparer(int e1, int e2) {
        if(e1 > e2) {
            System.out.println(e1 + " > " + e2);
        } else if(e1 < e2) {
            System.out.println(e1 + "<" + e2);
        } else {
            System.out.println(e1 + " = " + e2);
        }
    }
    
 public static void premier(int n) {
      if(n <= 1) {
          System.out.println(n + " n'est pas premier");
          return;
      }
      for(int i =2; i <= n/2; i++) {
          if(n%i == 0) {
              System.out.println(n + " n'est pas premier");
              return;
          }
      }
      System.out.println(n + " est premier");
  }

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
