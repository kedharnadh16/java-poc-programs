package com.methods;

import java.util.Scanner;

public class testmethods {

	static Scanner sc = new Scanner(System.in);

//
	void myPersnoal() {
		Scanner sc = new Scanner(System.in);
		System.out.print("enter your first name :");
		String name = sc.nextLine();
		System.out.print("enter  your last  name: ");
		String lastname = sc.nextLine();
		System.out.println("hello:" + name + "" + lastname);
		
	}

	void birth() {
		Scanner s = new Scanner(System.in);

		System.out.print("enter your birth place:");
		String place = s.nextLine();
		System.out.print("enter hospital name: ");
		String name = s.nextLine();
		System.out.print("enter the birth state:");
		String city = s.nextLine();
		System.out.println("your placeof birth is:" + place);
		System.out.println("hospital name is :" + name);
		System.out.println("your place of city is :" + city);

	}

	void family() {
		System.out.print("enter your father name");
		String name = sc.nextLine();
		System.out.print("enter your mother name");

		String mname = sc.nextLine();
		System.out.println(" your father  name is:" + name);
		System.out.println("your mother name is : " + mname);
		System.out.println("Do you have siblings? (true/false)");
		boolean hasSiblings = sc.nextBoolean();
		sc.nextLine();
		if (hasSiblings) {
			System.out.print("enter your sibling name:");
			String siblings1 = sc.nextLine();
			System.out.println(siblings1);
		} else {
			System.out.println("no Siblings : ");
		}
	}

	void school() {

		System.out.print("enter your school name: ");
		String scname = sc.nextLine();
		System.out.print("enter your scl city name:");
		String city = sc.nextLine();
		System.out.println(" your scl name is :" + scname);
		System.out.println(" your scl  city name is :" + city);

	}

	public static void main(String[] args) {
		testmethods t = new testmethods();
//	20
		t.leapyear();
	}

	void favschl() {

		System.out.print(" enter your fav  teacher :");
		String s = sc.nextLine();
		System.out.print("enter your fav sub is :");
		String s1 = sc.nextLine();
		System.out.print("fav freind is :");
		String s2 = sc.nextLine();

		System.out.print("enter your crush");
		String s3 = sc.nextLine();

		System.out.print("enter your fav book:");
		String s4 = sc.nextLine();

		System.out.println("your fav teacher is  :" + s);
		System.out.println("fav sub is :" + s1);
		System.out.println("fav frnd is :" + s2);
		System.out.println("your rush  :" + s3);
		System.out.println("your fav bookis :" + s4);

	}

	void favsports() {
		System.out.println("fav sport is ");
		String s = sc.nextLine();
		System.out.println("enter fav player");
		String s1 = sc.nextLine();
		System.out.println("fav sport is  :" + s);
		System.out.println("fav player is :" + s1);
	}

	void marks(int a, int b, int c, int d) {
		System.out.println("enter your marks t" + a);

		System.out.println("enter your marks maths" + b);

		System.out.println("enter your marks science" + c);

		System.out.println("enter your marks social" + d);

	}

	void schlmarks() {
		int i = 500;

		System.out.println("enter your telugu marks:");
		Integer i1 = sc.nextInt();
		System.out.println("enter your hindhi marks");
		Integer i2 = sc.nextInt();

		System.out.println("enter your english marks");
		Integer i3 = sc.nextInt();

		System.out.println("enter your science marks");
		Integer i4 = sc.nextInt();

		System.out.println("enter your social marks");
		Integer i5 = sc.nextInt();

		Integer totalmarks = i1 + i2 + i3 + i4 + i5;
		System.out.println(" your total marks is :" + totalmarks);

		if (totalmarks >= 200) {
			System.out.println("you are pass in exam");
		} else {
			System.out.println("you are fail");
		}
		double d = (totalmarks * 100) / i;

		System.out.println(d);

		if (d >= 65) {
			System.out.println(" first class");
		}

		else if (d >= 45) {
			System.out.println(" second class");
		}

		else if (d >= 35) {
			System.out.println("third class");
		} else {
			System.out.println("fail");
		}
	}

	void inter() {

		int i=1000;
		System.out.print("enter your college name :");
		String clgname = sc.nextLine();

		System.out.print("enter city of your college :");

		String clgCity = sc.nextLine();
		
		int marks1st = 470;
		System.out.println("enter your sanskrit marks:");
		Integer i1 = sc.nextInt();
		System.out.println("enter your english marks");
		Integer i2 = sc.nextInt();

		System.out.println("enter your 1b marks");
		Integer i3 = sc.nextInt();

		System.out.println("enter your 1a marks");
		Integer i4 = sc.nextInt();

		System.out.println("enter your physics marks");
		Integer i5 = sc.nextInt();

		System.out.println("enter your chemistry marks");
		Integer i6 = sc.nextInt();
		Integer totalmarks = i1 + i2 + i3 + i4 + i5 + i6;
		System.out.println(" your total marks is :" + totalmarks);

		int marks2nd = 530;
		System.out.println("enter your sanskrit marks:");
		Integer l1 = sc.nextInt();
		System.out.println("enter your english marks");
		Integer l2 = sc.nextInt();

		System.out.println("enter your 1b marks");
		Integer l3 = sc.nextInt();

		System.out.println("enter your 1a marks");
		Integer l4 = sc.nextInt();

		System.out.println("enter your physics marks");
		Integer l5 = sc.nextInt();

		System.out.println("enter your chemistry marks");
		Integer l6 = sc.nextInt();

		System.out.println("enter your physics  practical marks");
		Integer l7 = sc.nextInt();

		System.out.println("enter your chemistry practical marks");
		Integer l8 = sc.nextInt();

		Integer totalmark = l1 + l2 + l3 + l4 + l5 + l6;
		System.out.println(" your total marks is :" + totalmark);

		int total2yearmarks = totalmarks + totalmark;
		if (total2yearmarks >= 350) {
			System.out.println("you are pass in exam");
		} else {
			System.out.println("you are fail");
		}
		double d = (total2yearmarks * 100) / i;

		System.out.println(d);

		if (d >= 65) {
			System.out.println(" first class");
		}

		else if (d >= 45) {
			System.out.println(" second class");
		}

		else if (d >= 35) {
			System.out.println("third class");
		} else {
			System.out.println("fail");
		}
		

	}

	void leapyear() {
		
	System.out.println(" enter year");
	
		Integer i=sc.nextInt();
		
		
		
		
		
		if((i%4==0) ||(i%400==0) && (i%100!=0)) {
			System.out.println("it is leap year");
			
		}
	}
	
}
