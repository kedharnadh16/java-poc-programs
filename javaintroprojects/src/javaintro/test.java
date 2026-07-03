  package javaintro;

class A {
	B b;

	@Override
	protected void finalize() throws Throwable {
		System.out.println("finalize method called");
	}

}

class B {
	A a;

	@Override
	protected void finalize() throws Throwable {
		System.out.println("finalize method called");
	}

}

public class test {

	@Override
	protected void finalize() throws Throwable {
		System.out.println("finalize method called");
	}

	void hello() {

		test t5 = new test();
		System.out.println("hello");

	}

	public static void main(String[] args) {

		test t1 = new test();
		test t2 = new test();
		test t3 = new test();

		t1 = null; // nullify

		t2 = t3;// re assign
		new test();// anonymous referenced object

		t2.hello();// method call out of scope

		A obj1 = new A();
		B obj2 = new B();
		System.out.println(t2);//javafirstproject.test@251a69d7
		System.out.println(t1);//null
		System.out.println(t3);//javafirstproject.test@251a69d7
		obj1.b = obj2;
		obj2.a = obj1;

		obj1 = null;
		obj2 = null; 

		System.gc();

	}
}
