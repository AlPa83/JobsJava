public class extra {
    public static void main(String[] args) {

        int hauteur; // variable unique pour toutes les parties
        String reset = "\033[0m";

        // ======= Partie 1 : mon beau sapin =======
        hauteur = 5;
        String[] couleurs = {
                "\033[0;93m", // jaune
                "\033[0;91m", // rouge
                "\033[0;92m", // vert
                "\033[0;95m", // violet
                "\033[0;94m"  // bleu
        };

        for (int i = 1; i <= hauteur; i++) {
            for (int j = 1; j <= hauteur - i; j++) System.out.print(" ");

            String couleur = couleurs[(i - 1) % couleurs.length];

            for (int j = 1; j <= 2 * i - 1; j++) System.out.print(couleur + "*");

            System.out.println(reset);
        }

        System.out.println();

        // ======= Partie 2 : USA Style =======
        int lignes = 13;
        int colonnes = 26;
        String rouge = "\033[0;91m";
        String blanc = "\033[0;97m";

        for (int i = 0; i < lignes; i++) {
            for (int j = 0; j < colonnes; j++) {
                if (i % 2 == 0) {
                    System.out.print(rouge + "*" + reset + " ");
                } else {
                    System.out.print(blanc + "*" + reset + " ");
                }
                System.out.print(" ");
            }
            System.out.println();
        }

        System.out.println();

        // ======= Partie 3 : Losange Couleurs =======
        hauteur = 5;

        // variable couleurs pour le losange
        couleurs = new String[]{
                "\033[0;93m", // jaune
                "\033[0;94m", // bleu
                "\033[1;97m", // blanc
                "\033[0;91m"  // rouge
        };

        // Partie haute
        for (int i = 1; i <= hauteur; i++) {
            String couleur = couleurs[(i - 1) % couleurs.length];

            for (int j = 1; j <= hauteur - i; j++) System.out.print(" ");
            for (int j = 1; j <= 2 * i - 1; j++) System.out.print(couleur + "*");
            System.out.println(reset);
        }

        // Partie basse
        for (int i = hauteur - 1; i >= 1; i--) {
            String couleur = couleurs[(i - 1) % couleurs.length];

            for (int j = 1; j <= hauteur - i; j++) System.out.print(" ");
            for (int j = 1; j <= 2 * i - 1; j++) System.out.print(couleur + "*");
            System.out.println(reset);
        }

    }
}
