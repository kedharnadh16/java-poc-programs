package com.logicalConditions.fltest;

import java.util.Scanner;

public class factil {

	
	
static	int factorialFind(int n) {
		
		
		int fact=1;
		
		for(int i=1;i<=n;i++) {
			
			fact=fact *i;
		
		}
		return fact;
		
		
	}
	public static void main(String[] args) {
		
		System.out.println("enter a number");
		
		Scanner sc=new Scanner(System.in);
		
		int n=sc.nextInt();
		 
		
		
	int factorial=	factorialFind(n);
		System.out.println(" factoria of a number is   :"+ factorial);

	}

}
