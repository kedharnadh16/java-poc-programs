package com.atm;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;


 public class mainAtmImpl implements atmService {

	atm Atm = new atm();
	Map<Double, String> ministmt = new HashMap<>();

	public void checkBalance() {
		System.out.println(" available balance is " + Atm.getBalance());

	}

	public void withdraw(double withdrawAmount) {
		if (withdrawAmount % 500 == 0 || withdrawAmount % 200 == 0) {
			if (withdrawAmount <= Atm.getBalance()) {
				System.out.println(" collect cash  " + withdrawAmount);
				Atm.setBalance(Atm.getBalance() - withdrawAmount);
				ministmt.put(withdrawAmount, " amount withdrawn");
				checkBalance();

			} else {
				System.out.println("Insufficient balance");
			}

		} else {
			System.out.println(" enter the amount in terms of 200 0r 500");
		}

	}

		public void deposit(double depositeAmount) {
		System.out.println(" depoiste amount is " + depositeAmount);
		Atm.setBalance(Atm.getBalance() + depositeAmount);
		ministmt.put(depositeAmount, "depostied sucessfully");
	}


	public void miniStmt() {
		Set<Double> set = ministmt.keySet();

		for (Double d : set) {
			System.out.println(d + "=" + ministmt.get(d));
		}
	}

}
