package com.logicalConditions.fltest;

import java.util.Scanner;

public class binary {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println(" enter the digit ");

		int n = sc.nextInt();

		tobinary(n);

	}

	public static void tobinary(int n) {

		String binary = "";

		

		while (n > 0) {
			 int rn = n% 2;

			n = n / 2;


		binary=rn+binary;
		
	
		}
		System.out.println("binary num of given num is : "+binary);
	}

}
