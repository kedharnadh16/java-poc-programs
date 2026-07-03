package javaintro;


public class garbagecollector1 {

	@Override
	protected void finalize() throws Throwable {
		System.out.println("finalize method called");

	}

	void hello() {

		System.out.println("hello");

	}

	public static void main(String[] args) {
		garbagecollector1 g1 = new garbagecollector1();
		garbagecollector1 g2 = new garbagecollector1();
		garbagecollector1 g3 = new garbagecollector1();

		g1 = null;// nullyfing the object

		g2 = g3;// re assign the object

		new garbagecollector1();// anonyomous refernce object

		g2.hello();// method call out of scope

		A obj1 = new A();
		B obj2 = new B();

		obj1.b = obj2;
		obj2.a = obj1;

		obj1 = null;
		obj2 = null;

		System.gc();

	}

}
