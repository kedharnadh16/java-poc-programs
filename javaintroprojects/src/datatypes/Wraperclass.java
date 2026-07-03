package datatypes;

public class Wraperclass {

	Integer a = Integer.parseInt("44");
	
	
	Double b = Double.parseDouble("455");
	Float f = Float.parseFloat("4255");
	Boolean boo = Boolean.parseBoolean("true");
	Short s = Short.parseShort("33");
	Character k=Character.valueOf('2');

	byte x =Byte.parseByte("44");
	
	
	public static void main(String[] args) {
		
		Boolean b = Boolean.valueOf("true");

		System.out.println(b);
		Wraperclass w = new Wraperclass();
		Character ch='F';
//		System.out.println(Character.isLetter(ch));
//		System.out.println(Character.isDigit(ch));
//		System.out.println(w.a);
//		System.out.println(w.b);
//		System.out.println(w.f);
//		System.out.println(w.boo);
//		System.out.println(w.s);
//		System.out.println(w.x);
		System.out.println(w.k);
	}

}
