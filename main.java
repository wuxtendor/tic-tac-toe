import java.util.Scanner;
import java.util.Random;


public class main {
    public static void main(String[] args){
        Random random = new Random();
        Scanner scanner = new Scanner(System.in);
        int min=1;
        int max=128;
        int attempts=7;
        int guess;
        int result = random.nextInt(min, max+1);
        String comparator;
        System.out.print("Guess a number between 1 and 100: ");
        guess = scanner.nextInt();
        while (guess != result) {
            attempts--;
            comparator = (guess>result) ? "BIGGER":"LOWER";
            System.out.printf("Nope! %d attempts left, try again your number is %s: ", attempts, comparator);
            if (attempts == 0 && guess!=result) {
                System.out.println("You lost!");
                break;
            }
            guess = scanner.nextInt();
        }
        System.out.println("Correct!");
        scanner.close();
    }
}