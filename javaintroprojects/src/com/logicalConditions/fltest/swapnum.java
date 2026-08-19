package com.logicalConditions.fltest;

import java.util.Scanner;

public class swapnum {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println(" enter a number");
		int num = sc.nextInt();

		int swap = swaping(num);
		System.out.println(swap);

	}

	private static int swaping(int num) {

		int temp = num;

		int last = num % 10;

		int first = num;

		int digit = 0;

		while (first >= 10) {

			first = first / 10;

			digit++;

		}

		int divisor = 1;

		for (int i = 0; i < digit; i++) {
			divisor = divisor * 10;
		}

		int middle = (temp % divisor) / 10;
		int swap = last * divisor + middle * 10 + first;
		return swap;
	}

}
