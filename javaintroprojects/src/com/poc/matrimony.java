package com.poc;

import java.util.Scanner;

public class matrimony {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println(" enter your name");
		String name = sc.nextLine();

		System.out.println(" welcome to my matrimony " + name);

		System.out.println(" enter your assests");
		double assests = sc.nextDouble();

		System.out.println(" enter your salary");
		double salary = sc.nextDouble();

		if (assests >= 1000000.00 && salary >= 250000.00) {

			System.out.println(" okay lets start the  discussion ");

			System.out.println(" enter your age ");
			int age = sc.nextInt();

			if (age >= 26 && age <= 30) {
				System.out.println(" okay!! good to goo");

				System.out.println(" enter your height");
				float height = sc.nextFloat();

				if (height >= 5.5 && height <= 6.0) {
					System.out.println("okay good to goo");

					System.out.println("enter your weight");
					double weight = sc.nextDouble();

					if (weight >= 65 && weight <= 80) {
						System.out.println(" okay cool  ");

						System.out.println(" do you drink or smoke");
						boolean habbitStatus = sc.nextBoolean();

						if (!habbitStatus) {
							System.out.println("Ohh !  cool we will discuss more ");

							System.out.println(" do you have siblings");
							boolean sibilingStatus = sc.nextBoolean();

							if (sibilingStatus) {
								System.out.println(" oh!");
							} else {
								System.out.println(" we will meet soon!!");
							}

						} else {
							System.out.println(" sorry!we can leave now ");
						}

					} else {
						System.out.println(" go to gym ");
					}

				} else {
					System.out.println(" sorry we cant move forwad");
				}

			} else {
				System.out.println(" your age is tooo short or too long");
			}

		} else {
			System.out.println(" you can leave for now");
		}

	}

}
