public class Job03 {
    public static void main(String[] args) {

        for (int i = 0; i <= 100; i++) {

            if (i == 42) {
                System.out.println("La Plateforme_");
            }
            else if (i >= 0 && i <= 20) {
                System.out.println("_" + i + "_"); // nombres 0 à 20 entourés d’un _
            }
            else if (i >= 25 && i <= 50) {
                System.out.println("__" + i + "__"); // nombres 25 à 50 entourés de __
            }
            else {
                System.out.println(i); // les nombres normaux
            }

        }

    }
}
