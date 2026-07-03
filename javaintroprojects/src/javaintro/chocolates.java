package javaintro;

public class chocolates {
	static int chocolatePrice = 18;

	public static void main(String[] args) {

		int a = 390;
		int b = a / chocolatePrice;
		int c = b / 5;
		int d= a % chocolatePrice;
		

		System.out.println("your chocolates:" + b);
		System.out.println("extra chocolates is :" + c);
		System.out.println("total is " + (b + c));
		System.out.println("your remaing is:" + d);

	}

}