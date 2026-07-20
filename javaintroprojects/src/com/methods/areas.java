package com.methods;

import java.util.Scanner;

public class areas {
	
	
	static Scanner sc=new Scanner(System.in);
	
	
 double areaOfrectangel(double length,double breadth){
		double area=length*breadth;
		return area;
		
	}
	
 double areaOftriangle(double base,double height) {
	 double area=0.5*base*height;
	 return area;
	 
 }
	
 double areaOfCircle( double r) {
	 double area=Math.PI*r*r;
	 return area;
	 
 }
 
 double areaOfSquare(double s ,double s1) {
	 
	 double area=s*s;
	 return area;
	 
 }
 
	public static void main(String[] args) {
		areas t=new areas();
	System.out.println("*****************Area of rectangle************************");	
		System.out.print(" enter length:");
		double length=sc.nextDouble();
		 System.out.print("enter breadth");
		double breadth=sc.nextDouble();
	double area	=t.areaOftriangle(length, breadth);
		
		
		System.out.println("area of rectangle is:"+area);
		
	System.out.println("**************Area of triangle****************************");	
		
		System.out.print("enter base ");
		double base=sc.nextDouble();
		
		System.out.print("enter height ");
		double height=sc.nextDouble();
		
	 double	area1=t.areaOftriangle(base, height);
		System.out.println("area of triangle :"+area1);
		
		System.out.println("**************Area of square****************************");	
		
		System.out.print("side 1 is:");
		double side1=sc.nextDouble();
		
		System.out.print("side 2 is:");
		
		double side2=sc.nextDouble();
		
		double area3=t.areaOfSquare(side1, side2);
		
		System.out.println("area of squaree is:"+area3);
		
		System.out.println("**************Area of circle****************************");	
		
		System.out.print("enter area :");
		
		double r=sc.nextDouble();
		 double area4=t.areaOfCircle(r);
		 System.out.println("area of circle is:"+area4);
		 
			
		
	}

}
