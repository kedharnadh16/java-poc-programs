package com.methods;

import java.util.Scanner;

public class methodcall {
	static Scanner sc = new Scanner(System.in);

	void name() { // no return type no argument//

		System.out.print("enter your name :");
		String name = sc.next();

		System.out.print("enter age");

		int age = sc.nextInt();
		System.out.println("your name is :" + name);

		System.out.println("your age is :" + age);

	}

	String name1() {// return type with  no arguments
		System.out.print("enter your name :");
		String name = sc.next();

		System.out.print("enter age");

		int age = sc.nextInt();

		System.out.println("your name is :" + name);
		System.out.println(" your age is :" + age);
		return name;

	}
	
	
	void display(char a, String b) {   // no return type with arguments
		
		
		System.out.println("your gender is :"+ a);
		System.out.println("your name is :"+ b);
		
		
	}

	int show(int i, String s) {// with arguments and return type
		System.out.println("your name is :");
		System.out.println("your age is :");
		System.out.print("enter your name :");
		String name = sc.next();

		System.out.print("enter age");

		int age = sc.nextInt();

		System.out.println("your name is :" + name);
		System.out.println(" your age is :" + age);
		return age;

	}
	
	

	public static void main(String[] args) {

		methodcall m = new methodcall();
//		m.name();//// these is called method calling when you are creating an object then you directly call the method by using object reference variable .....
//
//		
//		
//		
//		
		String l1 = m.name1();
		System.out.println(l1);
		
		int l = m.show(0, null);
		m.display('m',"pandu");
		
	
	}
		

	}


