package com.logicalConditions.fltest;

import java.util.Scanner;

public class palindromefl {
	
	

	public static void main(String[] args) {

		System.out.println(" enter a number ");
		Scanner sc = new Scanner(System.in);

		int num = sc.nextInt();
		
		boolean palindrome = ispalindrome(num);

		if (palindrome) {

			System.out.println(" the given number is palinrome");
		} else {
			System.out.println(" not a palindrome");
		}

	}

	static boolean ispalindrome(int num) {
		int origin=num;
		int rem = 0;
		int rev = 0;

		while (num > 0) {

			rem = num % 10;

			rev = rev * 10 + rem;

			num = num / 10;
			 
		}
        if(origin==rev) {
        	return true;
        }
        return false;
       }

}
