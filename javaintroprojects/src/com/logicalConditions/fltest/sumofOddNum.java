package com.logicalConditions.fltest;

import java.util.Scanner;

public class sumofOddNum {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println(" enter the limit :");
		int num = sc.nextInt();

		sumofOdNois(num);

	}

	static void sumofOdNois(int num) {
		int sum = 0;

		for (int i = 1; i <= num; i++) {

			if (i % 2 != 0) {
				sum = sum + i;

			}

		}
		System.out.println(" sum off odd numbers is :" + sum);
	}
}
