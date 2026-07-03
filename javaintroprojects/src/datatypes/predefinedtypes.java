package datatypes;

public class predefinedtypes {
	
	
	int rollNo=101;
	
	String studentName="rahul";
	
	byte age=20;
	
	char gen='M';
	
	char sec='A';
	


	
	float percentage=82f;
	
	boolean passedStatus;
	
	
	char grade='A';
	
	

	public static void main(String[] args) {
		predefinedtypes d=new predefinedtypes();
		
		System.out.println(d.rollNo);
		System.out.println(d.age);
		System.out.println(d.studentName);
		System.out.println(d.gen);
		System.out.println(d.sec);
		{
			int sciencemarks=20;
			int javamarks=25;
			int pythonmarks=25;
			int adevops=23;
			int cmark=22;
			System.out.println(cmark);
			System.out.println(javamarks);
			System.out.println(javamarks);
			System.out.println(adevops);
			System.out.println(pythonmarks);
			
		}
		
		System.out.println(d.percentage);
		System.out.println(d.passedStatus);
		System.out.println(d.grade);
	
		
	}

}
