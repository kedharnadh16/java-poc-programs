package javaintro;

public class method1 {
	
	static  method1 m =new method1();
	
	
	static void method11() {
		m.method15();
		System.out.println("welcome to static method 1");
	}
	static void method12() {
		m.method16();
		System.out.println("welcome to static method 2");
	}
	static void method13() {
		m.method14();
		System.out.println("welcome to static method 3");
	}
	
	
void method14() {

	method12()	;
	System.out.println("welcome to instance method 1");

	
}
void method15() {

	method13()	;
	System.out.println("welcome to instance method 2");
	
}
void method16() {

	
	System.out.println("welcome to instance method 3");
}
	public static void main(String[] args) {

System.out.println("main method started");
method11();

	}

}
