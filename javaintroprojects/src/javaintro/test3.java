package javaintro;

public class test3 {

	static int x = 10;
    
	public static void main(String[] args) {
		
		test3 t1=new test3();
		test3 t2=new test3();
             t1=t2;
             
		
		  t1.x = 50;
	       

	        System.out.println(t2.x);
	     
	       
	}
	

}
