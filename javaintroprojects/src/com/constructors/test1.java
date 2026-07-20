package com.constructors;

public class test1 {

	String animalName;
	String animalType;
	int age;

	test1() {
		this.animalName = "cat";
		this.animalType = "pet";
		this.age = 2;

		System.out.println(" no arg constructor called");
		showanimalinfo();

	}

	test1(String animalName, String animalType) {
		this.animalName = animalName;
		this.animalType = animalType;
		this.age = 4;

		System.out.println(" two arg constructor called");

		showanimalinfo();

	}
	test1( String animalName,String animalType,int age){
		
		this.animalName = animalName;
		this.animalType = animalType;
		this.age = age;
		showanimalinfo();

		
	}

	public static void main(String[] args) {
		test1 t = new test1();

		test1 t2 = new test1("dog", "domistic");
		test1 t3 = new test1("dog", "domistic",5);

	}

	void showanimalinfo() {

		System.out.println("************************************");
		System.out.println(" animal name is :" + animalName);
		System.out.println(" animal type is:" + animalType);
		System.out.println(" animal age is :" + age);
		System.out.println("************************************");

	}

}
