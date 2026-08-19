package com.logicalConditions.fltest;

//check whether the given number is prime or not?? 

import java.util.Scanner;

public class primenumber {

	public static void main(String[] args) {
		System.out.println(" enter the number");
		Scanner sc = new Scanner(System.in);

		int n = sc.nextInt();

		isitprime(n);

		if (isitprime(n)) {

			System.out.println(" it is a prime number ");
		} else {
			System.out.println(" it is not a prime number");
		}
	}

	static boolean isitprime(int n) {

		if (n == 0 || n == 1) {
			return false;

		}
		for (int i = 2; i <= n /2; i++) {

			if (n % i == 0) {

				return false;

			}

		}
		return true;

	}

}
