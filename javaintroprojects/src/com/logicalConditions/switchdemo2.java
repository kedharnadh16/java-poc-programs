package com.logicalConditions;

import java.util.Scanner;

public class switchdemo2 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		
		System.out.println(" enter your grade ");
		char grade = Character.toUpperCase(sc.next().charAt(0));

	switch(grade) {
	
	
	case 'A' :
		
		System.out.println("excellent");
		break;
		
		
	case 'B':
		System.out.println(" good");
		break;
		
	case'c':
		System.out.println("average");
		break;
		
		
	case 'D':
		System.out.println("okay");
		break;
		
	case 'E':
		System.out.println("pass");
		break;
		default:
			System.out.println("invalid grade");
		
	}
		
	}

}
