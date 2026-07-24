package com.poc;

import java.util.Scanner;

public class organDonor {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println(" enter your name");
		String name = sc.nextLine();
		System.out.println("Welcome " + name + " to the Organ Donor Eligibility System.");

		System.out.println("enter your age ");
		int age = sc.nextInt();
		if (age >= 18 && age <= 45) {
			System.out.println("Age verification successful.");
			
			
			System.out.println(" enter your weight");
			double weight=sc.nextDouble();
			
			if(weight>=50 && weight<=80) {
				System.out.println(" Weight is within the acceptable range.");

				System.out.println("enter hemoglobin level");
				
				int hemoglobin=sc.nextInt();
				
				if(hemoglobin>=12 &&hemoglobin<25) {
					System.out.println(" Hemoglobin level is normal.");
					
					
					System.out.println(" enter your diabetes status");
					boolean diabetes=sc.nextBoolean();
					
					if(!diabetes) {
						System.out.println(" okay! lets discuss more ");
						
					System.out.println(" do you have any heart disease");	
					
					boolean heartStatus=sc.nextBoolean();
					
					if(!heartStatus) {
						System.out.println(" good to hear!! lets discuss more");
						
						
						System.out.println(" do you have hiv");
						
						boolean hivStatus=sc.nextBoolean();
						if(!hivStatus) {
							System.out.println(" good to hear!! lets discuss more");
						
							System.out.println(" do you drink or smoke");
							
							boolean habitStatus=sc.nextBoolean();
							
							if(!habitStatus) {
								System.out.println("Congratulations, John! ");
								System.out.println("You are eligible to become an Organ Donor.");
								System.out.println(" Thank you for saving lives.");
								
							}else {
								System.out.println("thats not good for health");
							}
							
						}else {
							System.out.println(" Rejected: sorry! you have HIV");
						}
						
					}else {
						System.out.println(" Rejected: sorry! you have heart problem");
					}
						
						
						
					}else {
						System.out.println("Rejected: sorry! you have diabetes");
					}
					
					
					
				}else {
					System.out.println("Rejected: your hemoglobin status not in range");
				}
				
				
			}else {
				System.out.println(" Rejected: weight must be between 50 to 80.");
			}

		} else {
			 System.out.println("Rejected: Age must be between 18 and 45.");
		}

	}

}
