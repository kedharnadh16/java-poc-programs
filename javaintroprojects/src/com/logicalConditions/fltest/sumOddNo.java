package com.logicalConditions.fltest;

import java.util.Scanner;

//Write a program to print sum off odd numbers in a given num???
public class sumOddNo {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println(" enter the number ");

		int num = sc.nextInt();

		sumofOddis(num);

	}

	static void sumofOddis(int num) {

		int sum = 0;

		while (num > 0) {

			int digit = num % 10;

			if (digit % 2 != 0) {

				sum = sum + digit;

			}

			num = num / 10;

		}

		System.out.println(" sum of odd numbers is :" + sum);
	}

}
