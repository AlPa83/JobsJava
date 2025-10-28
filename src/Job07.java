public class Job07 {
    public static void main(String[] args) {

        int hauteur = 5;

        for (int i = 1; i <= hauteur; i++) {      // boucle pour chaque ligne
            for (int j = 1; j <= hauteur - i; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= 2 * i - 1; j++) {        // afficher étoiles
                System.out.print("*");
            }
            System.out.println();
        }

    }
}
