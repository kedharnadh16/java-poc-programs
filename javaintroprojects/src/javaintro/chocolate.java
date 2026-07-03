package javaintro;

public class chocolate {
	int a=10;
    float b=30.6f;
    double c=455.00;
    
    
    void display(int a, int b) {
    	chocolate c=new chocolate();
		
    	 System.out.println(a);
    	    System.out.println(b);
    	 
    	    
    }
    
    void show(float a,float b) {
   	 System.out.println(a);
	    System.out.println(b);

   	  
    }
    void remain(double a,double b) {
    	System.out.println(a);
	    System.out.println(b);	
    }
    
	public static void main(String[] args) {
		chocolate c1=new chocolate();
		
   
     c1.display(10,45);
    
      c1.show(4566f, 04744f);    
      c1.remain(4555555,4339998);
      
     
	}

}
