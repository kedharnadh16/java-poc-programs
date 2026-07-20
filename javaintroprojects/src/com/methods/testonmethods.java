package com.methods;

public class testonmethods {

	void add(int i, double j) {

		System.out.println("addition of 2 num:" + (i + j));
       sum(2224f,33);
       
	}

	void sum(float f, int i) {
		System.out.println("sum of 2 num:" + (f - i));
		mul((int) 2500,33);
		
	
	}
	void mul(int s,long d) {
		System.out.println("mul of 2 num :"+(s*d));
		div((short)22,(short)33);
		
	}
	void div(short s,short l){
		System.out.println("div of 2 num :"+(s/l));
		mod(55,6);
	}

	void mod( int i ,int j) {
		
		System.out.println("mod of 2 num :"+i%j);
		
	}
	
	void main(String[] args) {

		add(2, 4000);
//     
      
      
      
	}

}
