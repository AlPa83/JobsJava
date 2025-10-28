public class Job06 {
    public static void main(String[] args) {

        int largeur = 40;
        int hauteur = 10;

        for (int i = 0; i < hauteur; i++) {       // boucle pour chaque ligne
            for (int j = 0; j < largeur; j++) {   // boucle pour chaque colonne
                System.out.print("*");
            }
            System.out.println();
        }

    }
}

