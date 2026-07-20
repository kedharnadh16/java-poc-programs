package javaintro;

public class method {


	public static void method1() {
		System.out.println("welcome to method 1");
		method2();

	}

	public static void method2() {
		System.out.println("welcome to method 2");
		method3();
	}

	public static void method3() {
		System.out.println("welcome to method 3");
		

	}

	void method21() {
		System.out.println("welcome to instance1");
		method22();

	}

	void method22() {
		System.out.println("welcome to instance2");
	
		method23();
	}

	void method23() {
		System.out.println("welcome to instance3");
		method1();
	

	}

	public static void main(String[] args) {
		method m = new method();
	

		m.method21();
	

	}

}
