package com.logicalConditions;

import java.util.Scanner;

public class testdemo1 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println(" Enter your age ");

		int age = sc.nextInt();

		if (age <= 5) {
			System.out.println(" you are a kid ");
		} else if (age <= 10) {
			System.out.println(" you are a child");
		} else if (age <= 18) {

			System.out.println(" you are in teenage");
		}

		else if (age >= 18 && age<=30) {   
			System.out.println("you are in young age  ");

		} else if (age>=30 && age<=60){

			System.out.println(" you are in middele age ");}
			
			else if(age>60) {
				System.out.println(" you are in old age");
			}
		}

	}

