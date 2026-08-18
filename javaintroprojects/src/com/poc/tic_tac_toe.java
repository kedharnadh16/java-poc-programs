package com.poc;

import java.util.Scanner;

public class tic_tac_toe {

	static char[][] ar = { { ' ', ' ', ' ' }, { ' ', ' ', ' ' }, { ' ', ' ', ' ' } };
	static Scanner sc = new Scanner(System.in);
	static char player = 'X';

	public static void main(String[] args) {
		System.out.println("welcome to tic tac toe game ");
		displayBoard();
		while (true) {

			System.out.println(player + "'s your turn");
			System.out.println("enter the row :");
			int row = sc.nextInt();
			System.out.println("enter the column:");
			int col = sc.nextInt();

			// row and columns check

			if (row < 0 || row > 2 || col < 0 || col > 2) {
				System.out.println("ENTERS THE VALUES BETWEEN 0 AND 2");
				continue;
			}
			// position check
			if (ar[row][col] != ' ') {
				System.out.println("INVALID MOVE OR SPACE ALREADY OCCUPIED");
				continue;

			} // store values
			ar[row][col] = player;

			displayBoard();

		
			// check winner
			if (winnerCheck()) {

				System.out.println(player + " is the winner ");
				break;

			}

			// Check board full
			if (boardfull()) {
				System.out.println("Board is full. Game Draw!");
				break;

				
			}
			// Change player
			player = (player == 'X') ? 'O' : 'X';

		}
	}

	private static boolean winnerCheck() {
		// rows check for winner

		for (int i = 0; i < 3; i++) {
			if (ar[i][0] == player && ar[i][1] == player &&  ar[i][2] == player) {
				return true;

			}

		}
		// column check for winner
		for (int i = 0; i < 3; i++) {
			if (ar[0][i] == player &&  ar[1][i] == player&& ar[2][i] == player) {
				return true;
			}
		}
		// Diagonal
		if (ar[0][0] == player && ar[1][1] == player && ar[2][2] == player) {

			return true;
		}

		// Reverse diagonal
		if (ar[0][2] == player && ar[1][1] == player && ar[2][0] == player) {

			return true;
		}

		return false;
	}

	static boolean boardfull() {

		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 3; j++) {
				if (ar[i][j] == ' ') {
					return false;
				}
			}
		}

		return true;

	}

	static void displayBoard() {
		for (int i = 0; i < 3; i++) {
			System.out.println("-------------");
			for (int j = 0; j < 3; j++) {
				System.out.print("| " + ar[i][j] + " ");

			}
			System.out.println("|");
		}

		System.out.println("-------------");

	}

}
