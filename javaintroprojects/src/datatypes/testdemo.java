package datatypes;

public class testdemo {
	int i = 22;
	String name = "pandu";

	static int orgId=24;
	static String s1="narasimha";
	

	
	public static void main(String[] args) {
		testdemo v=new testdemo();
		
		System.out.println(v.i);
		System.out.println(v.name);
	  
		testdemo v1=new testdemo();
		
		System.out.println(v1);//@2b2fa4f7
		System.out.println(v1.hashCode());//498931366   //724542711
		
		
	v1.name="rahul";
	
	v1. i=25;
	

		System.out.println(v1.i);
		
		System.out.println(v1.name);
		
		testdemo v2=new testdemo();
		System.out.println(s1);
		System.out.println(orgId);
System.out.println("------------------------------------------");
		System.out.println(v2); //@2b2fa4f7
	System.out.println(v2.hashCode());//724542711
		
		System.out.println("..............");
		System.out.println(testdemo.s1);
		
		System.out.println(testdemo.orgId);
		System.out.println(";;;;;;;;;;;;;");
		
		System.out.println(v2.s1);
		System.out.println(v2.orgId);
		System.out.println(";;;;;;;;;;;;;;;;;;;;;;;;;;;;");
		testdemo v4=new testdemo();
		v4.name="ram";
		v4.i=27;
		
		System.out.println(v4.name);
		System.out.println(v4.i);
//		
		System.out.println(v4); //@2b2fa4f7//@7ad041f3
	System.out.println(v4.hashCode());//724542711//2060468723
		
	}

}
