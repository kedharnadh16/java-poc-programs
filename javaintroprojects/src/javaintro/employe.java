package javaintro;

public class employe {
	static String depName = "java developer";
	static int salary = 60000;
	int employeId;
	String employeName;

	public static void main(String[] args) {

		employe e1 = new employe();
		e1.employeId = 101;
		e1.employeName = "rahul";

		System.out.println("department:" + depName);

		System.out.println("salary:" + salary);

		System.out.println("employeId is :" + e1.employeId);

		System.out.println("employeName :" + e1.employeName);

		System.out.println("..................");

		employe e2 = new employe();
		e2.employeId = 102;
		e2.employeName = "raju";

		System.out.println("department:" + depName);

		System.out.println("salary:" + salary);

		System.out.println("employeId is :" + e2.employeId);

		System.out.println("employeName :" + e2.employeName);

		System.out.println("..................");

		employe e3 = new employe();
		e3.employeId = 103;
		e3.employeName = "ravi";

		System.out.println("department:" + depName);

		System.out.println("salary:" + salary);

		System.out.println("employeId is :" + e3.employeId);

		System.out.println("employeName :" + e3.employeName);

		System.out.println("..................");

		employe e4 = new employe();
		e4.employeId = 104;
		e4.employeName = "virat";

		System.out.println("department:" + depName);

		System.out.println("salary:" + salary);

		System.out.println("employeId is :" + e4.employeId);

		System.out.println("employeName :" + e4.employeName);

		System.out.println("..................");

		employe e5 = new employe();
		e5.employeId = 105;
		e5.employeName = "kholi";

		depName = "fullstack developer";
		salary = 80000;

		System.out.println("department:" + depName);

		System.out.println("salary:" + salary);

		System.out.println("employeId is :" + e5.employeId);

		System.out.println("employeName :" + e5.employeName);

		System.out.println("..................");

	}

}
