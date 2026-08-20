package com.atm;
import java.util.Scanner;

import com.atm.mainAtmImpl;


public class userInf {

	private static int status;
	
	public static void main(String[] args) {

		mainAtmImpl imp = new mainAtmImpl();

		Scanner sc = new Scanner(System.in);
		int atmpin = 3456;

		System.out.println(" welcome to atm");

		System.out.println(" enter atm pin:");
		int pin = sc.nextInt();

		
		if (atmpin == pin) {
			
			while(true) {

			System.out.println("1.checkBalance ");
			System.out.println("2.withdrawAmount");
			System.out.println("3.depositeAmount");
			System.out.println("4.view statement");
			System.out.println("5.exit");

			System.out.println(" enter your choice");
			int choice = sc.nextInt();
			switch (choice) {

			case 1:
				imp.checkBalance();
				System.out.println("________________________________");
				break;
			case 2:
				System.out.println(" enter withdraw amount");
				double withdrawAm = sc.nextDouble();
				imp.withdraw(withdrawAm);
				System.out.println("________________________________");
				break;
				

			case 3:
				System.out.println(" enter the deposite amount");
				double depositeAM = sc.nextDouble();

				imp.deposit(depositeAM);
				System.out.println("________________________________");
				break;

			case 4:
				imp.miniStmt();
				System.out.println("________________________________");
				break;
				
			case 5:
				System.out.println(" collect your card\n Thank you");
				System.exit(status);
				break;
				
				default:
					System.out.println(" envalid choice \n enter the correct choice");
					break;
					
			}}

		} else {
			System.out.println(" Invalid pin");
		}

	}

}
