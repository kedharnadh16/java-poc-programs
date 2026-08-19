package com.logicalConditions.fltest;

import java.util.Scanner;

public class sumoffact {

	public static void main(String[] args) {

		System.out.println(" enter a number ");

		Scanner sc = new Scanner(System.in);

		int num = sc.nextInt();

		boolean sumoffact = StrongNum(num);
		if (sumoffact) {
			System.out.println("is a stromg num");
		} else {
			System.out.println(" not a strong");
		}

		// int factorial=isfactorial();

	}

	static int isfactorial(int num) {

		int fact = 1;

		for (int i = num; i >= 1; i--) {

			fact = fact * i;
			System.out.println(fact);

		}
		return fact;

	}

	static boolean StrongNum(int num) {
		int origin = num;
		int sum = 0;
		int rem=0;
		while(num>0) {
		rem= num % 10;
System.out.println("num"+num);
		sum = sum + isfactorial(rem);
		num=num/10;
	  System.out.println("num" +origin);
	  System.out.println("sum" +sum);

	}
		return origin == sum;

}
}
