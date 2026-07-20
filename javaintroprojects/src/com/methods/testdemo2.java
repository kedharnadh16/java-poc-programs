package com.methods;

import java.util.Scanner;

public class testdemo2 {

	
	double studentResultAnalyzer(int m1, int m2, int m3, int m4) {
		int marks = m1 + m2 + m3 + m4;

		return marks;

	}

	double calculatePercentage(double totalmarks) {

		int i = 400;
		double d1 = totalmarks / i * 100;
		return d1;

	}

	double average(double d) {
		double d2 = d / 4;
		return d2;
	}

	double[] operations(double d, double d1) {
		double sum = d + d1;
		double sub = d - d1;
		double mul = d * d1;
		return new double[] { sum, sub, mul };

	}

	double[] dfg(double[] j) {
		double[] d10 = j;
		System.out.println(d10[0]);
		System.out.println(d10[1]);
		System.out.println(d10[2]);
		return d10;

	}

	double[] jk(double[] k) {
		double[] d11 = k;

		System.out.println(d11[1]);
		double add = d11[1] * 2;
		System.out.println(add);
		return d11;

	}

	public static void main(String[] args) {
		testdemo2 t = new testdemo2();

		Scanner sc = new Scanner(System.in);
		System.out.println("enter marks m1: ");
		int m1 = sc.nextInt();
		System.out.println("enter marks m2");
		int m2 = sc.nextInt();

		System.out.println("enter marks m3");

		int m3 = sc.nextInt();
		System.out.println("enter marks m3");

		int m4 = sc.nextInt();
		double totalmarks = t.studentResultAnalyzer(m1, m2, m3, m4);
		System.out.println(totalmarks);

		double d2 = t.calculatePercentage(totalmarks);

		System.out.println("percentage is :" + d2);

		double d3 = t.average(d2);
		System.out.println("average is :" + d3);

		double[] op = t.operations(43, 34);
		
		double[] c = t.dfg(op);
		double[] e = t.jk(c);

//		 
	}

}
