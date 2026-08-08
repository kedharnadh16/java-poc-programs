package com.oops;

import java.util.Scanner;

public class LoanImpl implements loan {

	static Scanner sc = new Scanner(System.in);

	 public String getCoustomerInfo() {
		System.out.println(" enter your name");
		String name = sc.next();
		return name;

	}

public	int getcoustomerAge() {
		System.out.println("Enter your  Age");
		int age = sc.nextInt();
		return age;

	}

public 	double getSalaryInfo() {
		System.out.println(" Enter Your Salary");
		double sal = sc.nextDouble();
		return sal;

	}

public	int cibilInfo() {
		System.out.println("Enter your cibil info");
		int cibil = sc.nextInt();
		return cibil;

	}


public	double getRoi() {
		double roi = 12;
		int cibil = cibilInfo();

		if (cibil >= 300 && cibil < 550) {
			System.out.println(" your cibil score is poor");
			roi = roi + 2;

		} else if (cibil > 550 && cibil < 650) {
			System.out.println(" average credit may aperoved dificulty");
			return roi;

		} else if (cibil >= 650 && cibil < 750) {
			System.out.println(" credit score is good ");
			return roi = roi - 2;

		} else if (cibil >= 750 && cibil <= 900) {
			System.out.println("credit Score is Excellent ");
			return roi = roi - 4;

		} else
			System.out.println(" Invalid Cibil Score ");

		return roi;

	}

public	boolean isvalidPhn() {
		System.out.println(" enter your phn number :");
		String phn = sc.next();
		boolean isvalid = phn.matches("^[6-9][0-9]{9}$");

		return isvalid;
	}
	
public	boolean isvalidAdhar() {
		System.out.println(" enter your Adharnumber :");
		String adhar=sc.next();
		
		boolean isadharvalid=adhar.matches("^[2-9][0-9]{11}$");
		 return isadharvalid;
	}
	
public	boolean isvalidPan() {
		System.out.println("entner your pan number: ");
		String pan=sc.next();
		boolean ispanvalid=pan.matches("^[A-Z]{5}[0-9]{4}[A-Z]{1}$");
		return ispanvalid;
		
		
	}
	
	
	public static void main(String[] args) {
		System.out.println(" Welcome to  HB Banking Loan");

		LoanImpl p = new LoanImpl();
		boolean validPhn = p.isvalidPhn();
		boolean validAdhar=p.isvalidAdhar();
		
		boolean validPan=p.isvalidPan();
		
		

		if (validPhn&&validAdhar&&validPan) {String name = p.getCoustomerInfo();

		System.out.println("welcome to HBI banking loan mr:" + name);

		int age = p.getcoustomerAge();

		double salary = p.getSalaryInfo();

		int cibil = p.cibilInfo();

			if (salary >= 80000 && (age >= 20 && age <= 60) && (cibil >= 300 && cibil <= 900)) {

				System.out.println("Congargulations you are eligible for loan");
				System.out.println(" your rate of intrest is :" + p.getRoi());

			} else {
				System.out.println("Focus on your career to get loans!!!!");
			}
		}else {
			System.out.println(" Invalid details !!");
		}
	}
}
