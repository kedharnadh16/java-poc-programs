package com.oops;

public class carLoan extends LoanImpl {public static void main(String[] args) {
	System.out.println(" Welcome to car  Loan");

//	LoanImpl p = new LoanImpl();
	carLoan c=new carLoan();
	
	boolean validPhn = c.isvalidPhn();
	boolean validAdhar=c.isvalidAdhar();
	
	boolean validPan=c.isvalidPan();
	
	

	if (validPhn&&validAdhar&&validPan) {String name = c.getCoustomerInfo();

	System.out.println("welcome to HBI banking loan mr:" + name);

	int age = c.getcoustomerAge();

	double salary = c.getSalaryInfo();

	int cibil = c.cibilInfo();

		if (salary >= 40000 && (age >= 22 && age <= 60) && (cibil >= 300 && cibil <= 900)) {

			System.out.println("Congargulations you are eligible for car loan");
			System.out.println(" your rate of intrest is :" + c.getRoi());

		} else {
			System.out.println("Focus on your career to get loans!!!!");
		}
	}else {
		System.out.println(" Invalid details !!");
	}
}
}



