package com.logicalConditions.fltest;

import java.util.Scanner;

public class forloopdemo1 {

	static void oddnum(int num) {
		
	int	count=0;


		for (int i = 1;;i++) {
		if(i%2==1) {
			count++;
		
			
			if ( count==num) {
				System.out.println(i);
				
				break;
				
			}

		}
	}
	}
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println(" enter a number");
		int num = sc.nextInt();

		oddnum(num);

	}

}
