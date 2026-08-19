package com.logicalConditions.fltest;

import java.util.Scanner;

public class disariumNum {

	// disarium

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println(" enter a number ");
		int n = sc.nextInt();
		boolean isdisarium=isdisariumNum(n);

		if(isdisarium) {
			System.out.println(" the given  num is disarium");
			
		}else {
			System.out.println(" not a disarium");
		}
	}
	

	static boolean isdisariumNum(int n) {

		int digits = 0;
		int temp = n;

		while (temp > 0) {
			digits++;
			temp = temp / 10;

		}
		temp = n;
		int sum = 0;

		while (temp > 0) {

			int digit = temp % 10;

			int power = Math.powExact(digit, digits);
			sum = sum + power;

			digits--;
			temp = temp / 10;

			if (sum == n) {
				return true;
			}

		}

		return false;

	}

}
