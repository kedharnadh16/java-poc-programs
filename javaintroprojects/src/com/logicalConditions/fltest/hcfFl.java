package com.logicalConditions.fltest;

import java.util.Scanner;

public class hcfFl {

	public static void main(String[] args) {
	
		
		System.out.println(" enter frist  number ");
		
		Scanner sc=new Scanner(System.in);
		
		int a=sc.nextInt();
		System.out.println(" enter frist  number ");
		int b=sc.nextInt();
		
		int lcmofNum=lcm(a,b);
		
System.out.println(lcm(a,b));
		
		
		

	}

	private static int lcm(int a,int b) {
		
		  int lar=(a>b?a:b); 
		  while(true) {
			 
		 if(lar%a==0 && lar%b==0) {
			 
			 return lar;
			 
		 }
		 lar++;
		
		  }
		
	
		
	}

}
