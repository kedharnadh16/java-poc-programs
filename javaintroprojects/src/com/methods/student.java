package com.methods;

public class student {
	
	int a;
	int b;
	
	student(){
		System.out.println("no  arg constructed called ");
		
		
	}
	
	student(int a,int b){
		System.out.println("perametarized constructor");
		System.out.println(a+b);
		
		
	}

	public static void main(String[] args) {
	
		
		student t1=new student();
		
		student t2=new student(7,8);
		
				
	}

	

}
