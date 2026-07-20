package com.methods;

public class bank {

	 double balance = 25000;

	void balance() {
		System.out.println("your balance is :" + balance);

	}

	void deposite(double amount) {

		 balance= balance + amount;

		System.out.println("deposite amount is :" + amount);
		System.out.println("your currenrt balance is :" + balance);

		

	}

	void withdraw(double d) {
	 balance = balance - d;
		System.out.println("withdraw amount is :" + d);
        System.out.println("your currenrt balance is :" + balance);
	}

	public static void main(String[] args) {
		bank b = new bank();
		b.balance();
		
		b.deposite(5000);
//		b.withdraw(3000);
	}

}
