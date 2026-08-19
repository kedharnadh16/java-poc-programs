package com.logicalConditions.fltest;

import java.util.Scanner;

public class neonNumber {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println(" enter a number");
		int n = sc.nextInt();

		boolean neon = isneonNumber(n);

		if (neon) {
			System.out.println("the given number is neon number");
		} else {
			System.out.println(" not a neon number");
		}

	}

	static boolean isneonNumber(int n) {
		boolean status = false;

		int temp = n;
		int sum = 0;
		int n1 = n * n;

		while (n1 > 0) {

			int neon = n1 % 10;
			sum = sum + neon;
			n1 = n1 / 10;

		}
		if (sum == temp) {
			return true;
		}
		return status;

	}

}
