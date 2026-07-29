package com.logicalConditions;

import java.util.Scanner;

public class testonifelse {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("are you attended the exam");
		boolean attendStatus=sc.nextBoolean();
		if(attendStatus) {
			System.out.println("enter your marks");
		
		
		System.out.println(" enter your engilsh marks");
		double engMraks = sc.nextDouble();

		System.out.println("enter yout hindhi marks");
		double hindhiMarks = sc.nextDouble();

		System.out.println(" enter your telugu marks");
		double teluguMarks = sc.nextDouble();

		System.out.println(" enter your sciencemarks ");
		double scienceMarks = sc.nextDouble();

		System.out.println(" enter your maths marks");
		double mathsMarks = sc.nextDouble();

		double totalpercentage = (engMraks + hindhiMarks + teluguMarks + scienceMarks + mathsMarks) * 100 / 500;
		System.out.println("percentage :"+totalpercentage);

		if (totalpercentage >= 90) {
			System.out.println("A");
		} else if (totalpercentage >= 80) {
			System.out.println("B");
		} else if (totalpercentage >= 70) {
			System.out.println("C");
		}else if(totalpercentage>=60) {
			System.out.println("D");
		
		}else if(totalpercentage>=50) {
			System.out.println("E");
		}else if(totalpercentage<40) {
			System.out.println("F");
		}
		}
		else {
			System.out.println(" sorry you are not attended the exam");
		}
		
	

}}