package com.methods;

public class recharge {
	void plandetails() {
		System.out.println("Current Recharge Plan");
		System.out.println("plan Name:unlimited 299");
		System.out.println("data : 1.5 gb/day");
		System.out.println("calss:unlimited");

	}

	void recharge(double amount) {
		System.out.println("recharge sucessfully");
		System.out.println("recharge amount is :" + amount);

	}

	void main(String[] args) {
		recharge r = new recharge();
		r.plandetails();
		System.out.println("..................");
		r.recharge(299);
		System.out.println("..................");

	}

}
