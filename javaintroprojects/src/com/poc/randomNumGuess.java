package com.poc;

import java.util.Random;
import java.util.Scanner;

public class randomNumGuess {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		Random random = new Random();

		String yn = " ";


		int chances = 3;
		boolean guessed = false;

		System.out.println("RANDOM NUMBER GUESSING GAME ");
		System.out.println("Guess a number between 1 and 100");
		System.out.println("You have only 3 chances!");

		do {
			int randomNumber = random.nextInt(10) + 1;

			for (int i = 1; i <= chances; i++) {

				System.out.print("Enter your guess: ");
				int guess = sc.nextInt();

				if (guess == randomNumber) {

					System.out.println(" Congratulations!");
					System.out.println("You guessed the correct number.");
					guessed = true;
					break;

				} else if (guess < randomNumber) {

					System.out.println("Too Low!");

				} else {

					System.out.println("Too High!");
				}

				System.out.println("Chances left: " + (chances - i));
			}

			if (!guessed) {
				System.out.println(" Game Over!");
				System.out.println("The correct number was: " + randomNumber);
			}

			System.out.println(" do you want to continue the game !! yes/no");
			yn = sc.next();

		} while (yn.equalsIgnoreCase("yes"));

		sc.close();
	}
}
