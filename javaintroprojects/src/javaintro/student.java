package javaintro;

public class student {
	 static String studentName;
	 static String studentBranch;
	 
	 int studentId;
	 int studentMarks;
	 String studentSection;
	 
	 

	public static void main(String[] args) {
		
		
		
		 studentName="rahul";
		 studentBranch="CSE";
		 
		student s1=new student();
		s1.studentId=101;
		s1.studentMarks=98;
		s1.studentSection="A";
		
		
		System.out.println( student.studentName);
		
		System.out.println(student. studentBranch); 
		
		System.out.println(s1.studentSection);
		
		System.out.println(s1.studentId);
		
		System.out.println(s1.studentMarks);

	

	}

}
