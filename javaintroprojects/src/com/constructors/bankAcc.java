package com.constructors;

public class bankAcc {

	String accHolder;
	long accNum;
	double balance;

	bankAcc(String accHolder, long accNum, double balance) {
		System.out.println(" 4 ARG CONSTRUCOTOR");
		this.accHolder = accHolder;
		this.accNum = accNum;
		this.balance = balance;

	}

	bankAcc(bankAcc b1) {
		
		System.out.println(" copy consructor called");
		
		this.accHolder = b1.accHolder;
		this.accNum = b1.accNum;
		this.balance = b1.balance;


	}

	public static void main(String[] args) {
		bankAcc b = new bankAcc("raju", 2364866386l, 25000);

	

		bankAcc b1 = new bankAcc(b);
		b1.deposite(2500);
		
		
		b1.showinfo();
		
	}

	void showinfo() {
		System.out.println(" accholder name is :" + accHolder);
		System.out.println(" acc number is :" + accNum);
		System.out.println(" acc balance is :" + balance);

		System.out.println("****************************************");
	}
	void deposite(double amount) {
		balance+=amount;
		
		
	}
}
