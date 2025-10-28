public class Job04 {
    public static void main(String[] args) {

        for (int i = 1; i <= 100; i++) {
            if (i % 3 == 0 && i % 5 == 0) {
                System.out.println("FizzBuzz"); // multiples de 3 et 5
            }
            else if (i % 3 == 0) {
                System.out.println("Fizz"); // multiples de 3 uniquement
            }
            else if (i % 5 == 0) {
                System.out.println("Buzz"); // multiples de 5 uniquement
            }
            else {
                System.out.println(i); // tous les autres nombres
            }
        }

    }
}
