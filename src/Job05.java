 public class Job05 {

     public static void main(String[] args) {
         System.out.println("=== Version française ===");
         premiers_0_1000_FR();
         System.out.println();
         System.out.println("Fin de la version française simplifiée, now we move onto English version with Math.sqrt");
         System.out.println();
         System.out.println("=== English version ===");
         prime_0_1000_EN();
     }

     // Version FR simplifiée sans Math.sqrt
     static void premiers_0_1000_FR() {
         for (int i = 2; i <= 1000; i++) {
             boolean estPremier = true;

             for (int diviseur = 2; diviseur < i; diviseur++) {
                 if (i % diviseur == 0) {
                     estPremier = false;
                     break;
                 }
             }

             if (estPremier) {
                 System.out.println(i);
             }
         }
     }

     // Version EN avec Math.sqrt
     static void prime_0_1000_EN() {
         for (int number = 2; number <= 1000; number++) {
             boolean isPrime = true;

             for (int divisor = 2; divisor <= Math.sqrt(number); divisor++) {
                 if (number % divisor == 0) {
                     isPrime = false;
                     break;
                 }
             }

             if (isPrime) {
                 System.out.println(number);
             }
         }
     }
 }
