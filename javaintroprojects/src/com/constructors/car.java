package com.constructors;

import java.util.Scanner;

public class car {
	String name;
	String brand;
	double price;
	String model;

	car() {

		System.out.println(" constructed called");

		Scanner sc = new Scanner(System.in);

		System.out.println(" enter car name :");

		String name = sc.next();
		
		this.name=name;
		

		System.out.println(" enter car brand :");
		String brand = sc.next();
		
		this .brand=brand;
		

		System.out.println(" enter car price :");
		
	
		
		

		double price = sc.nextDouble();
		this .price=price;
		
		sc.nextLine();

		System.out.println("enter car model :");

		String model = sc.next();
		
		this.model=model;
		

		show();

	}

	car(String name, String brand, double price, String model) {

		this.name = name;
		this.brand = brand;
		this.price = price;
		this.model = model;

		show();
	}
//	}


	public static void main(String[] args) {

		car c = new car();

		car c1 = new car("thar", "mahendra", 164000, "rocks");
		car c2=new car("hh","hhhd",89,"rro");
		
	}

	void show() {

		System.out.println("name of the car  :" + name);

		System.out.println("brand of the car :" + brand);

		System.out.println("name of the car  :" + price);
		System.out.println("model of the car  :" + model);

	}

}
