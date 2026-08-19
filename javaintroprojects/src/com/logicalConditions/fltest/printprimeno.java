package com.logicalConditions.fltest;

import java.util.Scanner;

// write a program to print the  prime numbers up to nth value ??


public class printprimeno {

	public static void main(String[] args) {

		System.out.println("enter the limit of the prime numbers");

		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();

		
		int count=0;
		
		for (int i = 1; i <= n; i++) {

			if (isprimeno(i)) {
				
				if(count % 2==0) {
					
				
				System.out.println(i );
			}
			count++;
			}
		}

	}

	static boolean isprimeno(int n) {
 
		if (n == 0 || n == 1) {
			return false;

		}
		for (int i = 2; i < n; i++) {

			if (n % i == 0) {

				return false;

			}

		}
		return true;
		
	}

}
