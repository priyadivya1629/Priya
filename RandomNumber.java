import java.util.Random;
import java.util.Scanner;

public class RandomNumber {
    public static void main(String[] args) {
        Random rand = new Random();
        Scanner input = new Scanner(System.in);

        int number = rand.nextInt(10) + 1;

        for (int i = 1; i <= 3; i++) {
            System.out.print("Enter guess: ");
            int guess = input.nextInt();

            if (guess == number) {
                System.out.println("Correct answer");
                
                return;
            } else {
                System.out.println("Wrong guess");
            }
        }

        
        System.out.println("Correct number is: " + number);
    }
}