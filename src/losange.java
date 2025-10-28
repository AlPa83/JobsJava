public class losange {
    public static void main(String[] args) {

        int hauteur = 5;

        // Partie haute du losange
        for (int i = 1; i <= hauteur; i++) {
            for (int j = 1; j <= hauteur - i; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= 2 * i - 1; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

        // Partie basse ("hauteur - 1" pour éviter de doubler la ligne du milieu)
        for (int i = hauteur - 1; i >= 1; i--) {
            for (int j = 1; j <= hauteur - i; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= 2 * i - 1; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}

