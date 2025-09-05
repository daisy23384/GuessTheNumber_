/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.guessthenumber.java;

/**
 *
 * @author RC_Student_lab
 */
       import java.util.Scanner;

public class GuessTheNumberJava {

   
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Step 1: Fix the number (e.g., 7)
        int secretNumber = 7;
        int guess;

        // Step 2: Ask the user to guess
        System.out.print("Guess a number between 1 and 10: ");
        guess = scanner.nextInt();

        // Step 3 & 4: Keep looping until guess is correct
        while (guess != secretNumber) {
            System.out.println("Try again!");
            System.out.print("Guess a number between 1 and 10: ");
            guess = scanner.nextInt();
        }

        // Step 5: When correct
        System.out.println("Congratulations! You guessed it!");

        scanner.close();
    }
}
