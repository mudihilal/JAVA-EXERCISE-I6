import java.util.Random;
import java.util.Scanner;

public class Exercise9_NumberGuessingGame {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random r = new Random();

        int secret = r.nextInt(100) + 1;
        int guess = 0, attempts = 0;

        while(guess != secret){
            System.out.print("Guess number (1-100): ");
            guess = sc.nextInt();
            attempts++;

            if(guess < secret)
                System.out.println("Too low");
            else if(guess > secret)
                System.out.println("Too high");
            else
                System.out.println("Correct! Attempts: " + attempts);
        }

        sc.close();
    }
}