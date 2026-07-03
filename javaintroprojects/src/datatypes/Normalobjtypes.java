package datatypes;



import java.math.BigDecimal;
import java.math.BigInteger;
 class Dog{
	 
 }
 
 class student{
	 
 }
public class Normalobjtypes {

	String s = "hari";
	StringBuffer s1 = new StringBuffer("hero");

	StringBuilder s2 = new StringBuilder("pavan");

	BigInteger s3 = new BigInteger("037572767576576757575756756576576");
	BigInteger s3I = new BigInteger("-5");
Integer i1;
Integer i2;

	BigDecimal s4 = new BigDecimal("9788596895685895689756565459.999");

	Integer s5 = 127;
	
	Integer s5I=20;
	Integer s52=-12;
	Integer s53=-13;
	
	Float s6 = 44F;
	Character s7 = 8988;
	Boolean s8 = true;
	Double s9 = 4848588555545D;
	Byte s10 =  127;
	Short s11 = 32766;
	Long s12 = 12345665L;
	
	Dog d ;
	 student st1;
	 

	public static void main(String[] args) {
		Normalobjtypes t = new Normalobjtypes();
		Normalobjtypes t1=new Normalobjtypes();
		
		System.out.println(t.s);
		System.out.println(t.s1);
		System.out.println(t.s2);
		System.out.println(t.s3);
		System.out.println(t.s4);
		System.out.println(t.s5);
		System.out.println(t.s6);
		System.out.println(t.s7);
		System.out.println(t.s8);
		System.out.println(t.s9);
		System.out.println(t.s10);
		System.out.println(t.s11);
		System.out.println(t.s12);
		System.out.println(Math.abs(-10));
		
		System.out.println(t.s52+(t.s53));
		System.out.println(t.s52==t.s53);
		System.out.println(t.s3.add(t.s3I));
		System.out.println(t.i1==t.i2);
		System.out.println(t.s5==t1.s5);
		System.out.println(t.s3.multiply(t.s3I));
	
		System.out.println(t.d);
		System.out.println(t.st1);
		
	}
}
