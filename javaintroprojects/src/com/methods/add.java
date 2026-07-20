package com.methods;

import java.util.Arrays;

public class add {

	double[] calculator(double a, double b) {

		double arr[] = new double[4];
		double add = a + b;
		double sub = a - b;
		double mul = a * b;
		arr[0] = add;
		arr[1] = sub;
		arr[2] = mul;
		return arr;

	}
	double r(double a[]){
		System.out.println(a[0]);
		System.out.println(a[1]);
		System.out.println(a[2]);
		return 0;
		
	}

	public static void main(String[] args) {

		add obj = new add();

		double[] t = obj.calculator(6, 4);
		System.out.println(Arrays.toString(t));
		
		obj.r(t);
	
	}

}
