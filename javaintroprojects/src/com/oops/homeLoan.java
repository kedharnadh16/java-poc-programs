package com.oops;

import java.util.Scanner;

public class homeLoan extends LoanImpl {

	static Scanner sc = new Scanner(System.in);

	
	
	static void homeLoandoc() {

		System.out.println(" home loan documnets recevied sucessfully");
	}

	static void homeLoaninfo() {

		System.out.println("\n===== HOME LOAN DETAILS =====");

		System.out.println("Enter your home address:");
		String address = sc.next();

		System.out.println("Enter property type:");
		System.out.println("1. Flat");
		System.out.println("2. Independent House");
		System.out.println("3. Villa");

		int propertyType = sc.nextInt();

		System.out.println("Enter property value:");
		double propertyValue = sc.nextDouble();

		System.out.println("Enter loan amount required:");
		double loanAmount = sc.nextDouble();

		System.out.println("Enter loan tenure in years:");
		int tenure = sc.nextInt();

		System.out.println("Enter your employment type:");
		System.out.println("1. Salaried");
		System.out.println("2. Self Employed");

		int employmentType = sc.nextInt();

		System.out.println("\n===== HOME LOAN INFORMATION =====");

		System.out.println("Address: " + address);
		System.out.println("Property Value: " + propertyValue);
		System.out.println("Loan Amount: " + loanAmount);
		System.out.println("Loan Tenure: " + tenure + " years");

		if (propertyValue >= loanAmount) {

			double downPayment = propertyValue - loanAmount;

			System.out.println("Down Payment: " + downPayment);
			System.out.println("Home loan information submitted successfully!");

		} else {

			System.out.println("Loan amount cannot be greater than property value.");

		}
	}

	public static void main(String[] args) {
		System.out.println(" Welcome to home loan Loan");

//		LoanImpl p1 = new LoanImpl(); // parent object with parent reference 
//	by using parent reference and parent object we can call 
//		--parent class functionalities only

		homeLoan p = new homeLoan();//child reference with child object
//		we can call parent class functionalities and child class functionalities

//		LoanImpl p = new homeLoan();// parent class child reference
		//
		
		boolean validPhn = p.isvalidPhn();
		boolean validAdhar = p.isvalidAdhar();

		boolean validPan = p.isvalidPan();

		if (validPhn && validAdhar && validPan) {
			String name = p.getCoustomerInfo();

			System.out.println("welcome to HBI banking loan mr:" + name);

			int age = p.getcoustomerAge();

			double salary = p.getSalaryInfo();

			int cibil = p.cibilInfo();

			if (salary >= 60000 && (age >= 25 && age <= 60) && (cibil >= 300 && cibil <= 900)) {

				System.out.println("Congargulations you are eligible for home loan");
				System.out.println(" your rate of intrest is :" + p.getRoi());
				homeLoaninfo();
				homeLoandoc();

			} else {
				System.out.println("Focus on your career to get loans!!!!");
			}
		} else {
			System.out.println(" Invalid details !!");
		}

	}
}
