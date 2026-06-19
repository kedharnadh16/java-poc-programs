package javaintro;

public class parameter {

	static parameter p1 = new parameter();

	static void parameter1() {

		int a = 43;
		int b = 42;
		System.out.println(a + b);

	}

	void parameter2() {
		int c = 1;
		int d = 2;
		System.out.println(c + d);
		parameter1();

	}

	public static void main(String[] args) {

		System.out.println("addition of two numbers");
		

	}

}
