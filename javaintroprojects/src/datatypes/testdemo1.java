package datatypes;

public class testdemo1 {

	Integer empno = 20;
	String ename = "rahul";
	Float mothlysalary = 5000F;

	String hiredate = "20 / 06 / 2026";
	String exp = "2years";
	{
		Float anualsalary = mothlysalary * 12;
		Float bonus = anualsalary * 10 / 100;
		Float totalsalary = anualsalary + bonus;
		System.out.println("empno:" + empno);

		System.out.println("empname:" + ename);
		System.out.println("emphiredate:" + hiredate);
		System.out.println("empexp:" + exp);
		System.out.println("anualsalry:" + anualsalary);
		System.out.println("anualbonus:" + bonus);
		System.out.println("totalsalary:" + totalsalary);
	}

	public static void main(String[] args) {

		testdemo1 t1 = new testdemo1();
	

	

	}

}
