package com.logicalConditions.fltest;

import java.util.Scanner;

public class reverseDigit {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println(" enter the digit ");
		int n=sc.nextInt();
		
		int reversedigit=reversedigit(n);
		System.out.println(reversedigit); 

	}

	private static int reversedigit(int n) {
		
		int temp=n;
		
		int rev=0;
		int rem=0;
		
		while(n>0) {
			
			
			rem = n % 10;

			rev = rev * 10 + rem;

			n = n / 10;
			
			
			
			
		}
		
		
		
		
		
		return rev;
	}

}
