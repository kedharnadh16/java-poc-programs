package javaintro;

public class Bankmanagement {
	static int accNumber = 1000;
	String cusName;
	double balance;

	{

		accNumber++;

	}

	void display() {

		System.out.println("accountNumber:" + accNumber);

		System.out.println("customerName:" + cusName);

		System.out.println("accBalance:" + balance);

	}

	public static void main(String[] args) {

		Bankmanagement b1 = new Bankmanagement();
		b1.cusName = "rahul";
		b1.balance = 200000;

		b1.display();

		Bankmanagement b2 = new Bankmanagement();
		b2.cusName = "ravi";
		b2.balance = 30000;
		b2.display();

		Bankmanagement b3 = new Bankmanagement();

		b3.cusName = "rahul";
		b3.balance = 400000;
		b3.display();

	}

}
