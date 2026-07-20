package com.constructors;

public class laptop {

	String laptopName;
	String ram;
	double price;
	
	
	
	
	 laptop(String laptopName, String ram, double price) {
		super();
		this.laptopName = laptopName;
		this.ram = ram;
		this.price = price;
	
	}
void showinfo() {
	System.out.println(" laptopName is :"+ laptopName);
	System.out.println(" laptop ram is :"+ ram);
	System.out.println(" laptop price is :"+ price);
	
}

double add(double newprice) {
	newprice=price + newprice;
	return newprice;
	
	 
}

laptop(laptop l ,double a){
	this(l.laptopName ,l.ram,a);
	
	
}



	public static void main(String[] args) {

		laptop l=new laptop("dell","16GB",56799);
		l.showinfo();
		
		
	
		
	double a=	l.add(10000);
	laptop l1=new laptop(l,a);
	
	l1.showinfo();
	
		
	}

}
