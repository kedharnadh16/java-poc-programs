package com.constructors;



public class mobile {

	int productId;
	String productName;
	String brand;
	double price;
	String warranty;

	mobile(int productId, String productName, String brand, double price, String warranty) {
		this.productId = productId;
		this.productName = productName;
		this.price = price;
		this.brand = brand;
		this.warranty = warranty;


	}

	mobile(mobile b ,int productId) {

		this( productId, b.productName, b.brand, b.price, b.warranty);
	                                                                                              
		
		
		System.out.println(" copy constructor");
	}

	public static void main(String[] args) {

		mobile m = new mobile(101, "Iphone17 pro", "Apple", 149999, " 2 years");

		m.mobileInfo();
		mobile b = new mobile(m,102);
		
		b.mobileInfo();

	}

	void mobileInfo() {
		System.out.println("*************************************************");
		System.out.println("Product ID      : " + productId);
		System.out.println("Product Name    : " + productName);
		System.out.println("Brand           : " + brand);
		System.out.println("Price           : " + price);
		System.out.println("Warranty        : " + warranty);
		System.out.println("*************************************************");
	}
}
