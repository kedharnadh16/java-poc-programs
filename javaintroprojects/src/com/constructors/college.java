package com.constructors;

public class college {

	String clgName;
	String city;
	double count;

	college() {
		this( "vsm");
		System.out.println(" no arg constructor called ");
show();

	}

	college(String clgName) {
		
		System.out.println(" one arg constructor called");
		this.clgName=clgName;
		show();
		
	}

	college(String clgName, String city) {
	
		
		System.out.println(" two arg constructor called");
		show();
		

	}

	college(String clgName, String city, double count) {
		System.out.println(" two arg constructor called");
		
		this.clgName=clgName;
		this.city=city;
		this.count=count;

	}

	public static void main(String[] args) {
		college c = new college();
		college c1=new college("vsm","hyd");
	
	}


	void show() {
		System.out.println("clg name " + clgName);
		System.out.println(" clg city  is :" + city);
		System.out.println("count of students is :" + count);
	}

}
