package datatypes;

public class wrapperclassdemo2 {

	public static void main(String[] args) {
	
		Integer a=20;
		int b=a;
		int c=b;
		
		  System.out.println(a);
	        System.out.println(b);
	        System.out.println(c);
	        System.out.println(Integer.MAX_VALUE);
	        String s = "250";   

	        int number = Integer.parseInt(s);

	        System.out.println(number); 

	        System.out.println(Integer.toBinaryString(10));
	        System.out.println(Character.isUpperCase('a'));
	        System.out.println(Boolean.valueOf("false"));

       
	}

}
