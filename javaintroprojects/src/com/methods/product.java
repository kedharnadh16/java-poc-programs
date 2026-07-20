package com.methods;

import java.util.Scanner;

public class product {

	static  Scanner sc=new Scanner(System.in);
	
	    int produtId;
	   String prdName;
	   double price;
	
	
	
	product(int productId,String prdName1,double price2){
		
		System.out.println("enter product id :");
		
	int productId1=sc.nextInt();
	sc.nextLine();
	System.out.println(" enter product name : ");
	String prdName11=sc.next();
	sc.nextLine();
	System.out.println("enter product price :");
	
	double price21=sc.nextDouble();
	
	
		System.out.println("with arg constructor called");
	    prdName=prdName11;
	    produtId=productId1;
		price=price21;
		show();
		  produtId = productId;
		    prdName = prdName1;
		    price = price2;
show();

	}
		
	void show()	{
		System.out.println( " product name  :"+prdName);
		System.out.println(" product id is  :"+produtId);
		System.out.println( "product price is: "+price);
		}
	
	
	
	public static void main(String[] args) {

//		 product p = new product(0, null, 0);
		 
		 System.out.println("Enter product id:");
		    int id = sc.nextInt();

		    System.out.println("Enter product name:");
		    String name = sc.next();

		    System.out.println("Enter product price:");
		    double price = sc.nextDouble();

		    product p = new product(id, name, price);
	
		 
	

	}

}
