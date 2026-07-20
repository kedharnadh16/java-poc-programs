package com.projects;

public class Student {

	int studentId;
	String studentName;
	String course;
	double fee;
	double marks;
	

	Student(int studentId, String studentName, String course, double fee,double marks) {

		this.studentId = studentId;
		this.studentName = studentName;
		this.fee = fee;
		this.course = course;
		this.marks=marks;
		
	}
		
		
	void calculateGrade() {	
		
		if(marks>=90) {
			System.out.println("Grade              :A");
			
		}
			else if(marks>=75) {
				System.out.println(" Grade         : B");
			}
				else 	if(marks>=60) {
					System.out.println("Grade      : C");
					
				}
					
				
			
			
		
		else {
			System.out.println("Fail");
		}
		}


	

	void showInfo() {
		System.out.println("Student Id   : " + studentId);
		System.out.println("Student Name : " + studentName);
		System.out.println("Course       : " + course);
		System.out.println("Fee          : " + fee);
		System.out.println("marks         : " + marks);
		

	}

	public static void main(String[] args) {

		Student s = new Student(101, "rahul", "java Full Stack", 35000,85);

		s.showInfo();
		s.calculateGrade();
		

	}

}
