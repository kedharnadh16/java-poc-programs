package com.logicalConditions;

import java.util.Scanner;

public class switchdemo {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println(" enter jr number");

		int jrs = sc.nextInt();

		switch (jrs) {

		case 7:
			System.out.println(" mahendra Singh Dhoni");
			break;

		case 18:
			System.out.println(" virat kohli");
			break;

		case 45:
			System.out.println(" Rohith sharma");
			break;

		case 33:
			System.out.println(" hardik pandya");
			break;
			default :
				System.out.println("invalid num");

		}

	}

}
