/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package icetask4;
import java.util.Scanner;
/**
 *
 * @author letso
 */
public class IceTask6 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        Scanner scanner = new Scanner(System.in);

        // 1. Set the secret number (fixed). You can change this if you want.
        int secretNumber = 10;

        // 2. Prompt the user for their first guess
        System.out.print("Guess a number between 1 and 10: ");
        int guess = scanner.nextInt();

        // 3. Loop while the guess is NOT equal to the secret number
        while (guess != secretNumber) {
            System.out.println("Try again!");
            System.out.print("Guess again: ");
            guess = scanner.nextInt();
        }

        // 4. Once the guess is correct, exit the loop and congratulate
        System.out.println("Congratulations! You guessed it!");
        scanner.close();
    
    }
    
}
