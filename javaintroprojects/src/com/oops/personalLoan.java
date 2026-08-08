package com.oops;

import java.util.Scanner;

public class personalLoan extends  LoanImpl{

	static Scanner sc = new Scanner(System.in);
	public static void main(String[] args) {
		System.out.println(" Welcome to  PERSONAL Banking Loan");

		personalLoan p = new personalLoan();
//		 LoanImpl p=new  LoanImpl();
		 
		
		boolean validPhn = p.isvalidPhn();
		boolean validAdhar=p.isvalidAdhar();
		
		boolean validPan=p.isvalidPan();
		
		

		if (validPhn&& validAdhar && validPan) {String name = p.getCoustomerInfo();

		System.out.println("welcome to HBI banking loan mr:" + name);

		int age = p.getcoustomerAge();

		double salary = p.getSalaryInfo();

		int cibil = p.cibilInfo();

			if (salary >= 80000 && (age >= 20 && age <= 60) && (cibil >= 300 && cibil <= 900)) {

				System.out.println("Congargulations you are eligible for personal loan");
				System.out.println(" your rate of intrest is :" + p.getRoi());

			} else {
				System.out.println("Focus on your career to get loans!!!!");
			}
		}else {
			System.out.println(" Invalid details !!");
		}
	}
}


