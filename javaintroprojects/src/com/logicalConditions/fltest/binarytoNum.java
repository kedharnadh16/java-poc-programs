package com.logicalConditions.fltest;

import java.util.Scanner;

public class binarytoNum {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println(" enter a number");

		int n = sc.nextInt();

		binarytoNum(n);

	}

	static void binarytoNum(int n) {

		int sum = 0;
		int power = 0;

		while (n > 0) {

			int rem = n % 10;

			sum += rem * (Math.pow(2, power));
			power++;
			n = n / 10;

		}

		System.out.println(sum);

	}

}
