package com.constructors;

public class testthis {

	int year;
	String name;
	String model;
	String brand;
	double milage;

	testthis() {
      this(2005);

		System.out.println("no arg");
		
		
	}

	testthis(int year) {
		this(year,"yamaha");
		System.out.println(" one arg constructor");
	

	}

	testthis(int year, String name) {
		
		this(year,name,"rx");
		System.out.println(" 2 arg constructor  ");
	
	}

	testthis(int year, String name, String model) {
		
		this(year,name,model,"hhaa");
		System.out.println(" 3 arg constructor  ");
	

	}

	testthis(int year, String name, String model, String brand) {
		this(year,name,model,brand,32.00);
		System.out.println(" 4 arg constructor  ");


	}

	testthis(int year, String name, String model, String brand, double milage) {
		
		this.name=name;
		this.milage=milage;
		this.model=model;
		this.year=year;
		this.brand=brand;
		System.out.println("  5 arg constructor  ");
	
	}

	public static void main(String[] args) {

		testthis t = new testthis();
		t.show();
		testthis t1 = new testthis(2005);
		t1.show();
		testthis t2 = new testthis(2006, "yamaha");
		t2.show();

		testthis t3 = new testthis(2007, "enfield", "royal");
		t3.show();
		testthis t4 = new testthis(2008, "bajaj", "discovery", "no");
		t4.show();
		testthis t5 = new testthis(2008, "bajaj", "discovery", "no", 26.00);
		t5.show();
		
	}

	void show() {
		System.out.println("*********************************");
		System.out.println(" name is :" + name);
		System.out.println(" year  is :" + year);
		System.out.println(" model is :" + model);
		System.out.println(" brand is :" + brand);
		System.out.println("  milage is :" + milage);
		System.out.println("*********************************");
	}
}
