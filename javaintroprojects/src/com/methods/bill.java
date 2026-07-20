package com.methods;
import java.util.Scanner;

public class bill {
	void calculateBill() {

		Scanner sc = new Scanner(System.in);

		System.out.print("eneter name:");
		String customername = sc.next();
		sc.nextLine();
		System.out.print("last name:");
		String cu = sc.nextLine();

		

		
		System.out.print("units consumed:");
		
		int unitsConsumed = sc.nextInt();
		int cost=5;
		double total=unitsConsumed*cost;
		
		System.out.println("total consumed units:"+total);
		

	}

	public static void main(String[] args) {

		bill b = new bill();
	
		b.calculateBill();

		
		
	}

}

