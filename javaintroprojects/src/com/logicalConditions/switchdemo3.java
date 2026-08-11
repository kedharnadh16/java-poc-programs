package com.logicalConditions;

import java.util.Scanner;

public class switchdemo3 {

	public static void main(String[] args) {
System.out.println(" enter role");
		Scanner sc = new Scanner(System.in);
		String role = sc.next();

		switch (role.toLowerCase()) {
		case "admin":
			System.out.println("Full Acess");
			break;
		case "manager":
			System.out.println("Manage Employees");
			break;

		case "employee":
			System.out.println("Employee Dashboard");
			break;

		case "guest":
			System.out.println("Limited Access");
			break;

		default:
			System.out.println("Invalid Role");

		}
	}

}
