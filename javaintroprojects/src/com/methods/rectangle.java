package com.methods;

public class rectangle{

	
	void Area(int length,int breadth) {
		
		double area=length*breadth;
		
		System.out.println("total area:"+area);
	}

	public static void main(String[] args) {
		rectangle area=new rectangle();
		area.Area(20, 30);
		
		

	}

}
