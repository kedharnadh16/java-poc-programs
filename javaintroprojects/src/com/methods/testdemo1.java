package com.methods;

import java.util.Scanner;

public class testdemo1 {
	
	  Integer squareNumber(Integer n){
		Integer square=n*n;
		return square;
		
	}

	public static void main(String[] args) {

		 testdemo1 t=new  testdemo1 ();
		 Scanner sc=new Scanner(System.in);
		 System.out.println("enter the number");
		 Integer s=sc.nextInt();
		 
		 Integer a=t.squareNumber(s);
		System.out.println("square of the number is:"+a); 
	}

}
