public class Job02 {
    public static void main(String[] args) {

        for (int i = 0; i <= 1337; i++) {
            // On exclut les nombres suivants
            if (i == 26 || i == 37 || i == 88 || i == 1111) {
                continue;
            }
            System.out.println(i);
        }

    }
}
