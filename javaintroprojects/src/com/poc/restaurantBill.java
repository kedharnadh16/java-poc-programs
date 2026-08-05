package com.poc;

import java.util.Scanner;

public class restaurantBill {

	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {

		String again = "";
		String startersAgain = "";
		String biryaniAgain = "";
		String mealsAgain = "";
		String beveragesAgain = "";
		String dessertsAgain = "";
		String itemName = "";
		double price = 0;

		double grandTotal = 0;
		String bill = " ";

		System.out.println("************************");
		System.out.println("WELCOME TO MY RESTAURANT");
		System.out.println("************************");
		do {
			System.out.println("\n Menu Categories");
			System.out.println("1. starters");
			System.out.println("2. biryanis");
			System.out.println("3. meals");
			System.out.println("4. beverages");
			System.out.println("5. desserts");

			System.out.println("        ");
			System.out.println(" enter your category :");

			int category = sc.nextInt();

			switch (category) {

			case 1: {

				do {
					System.out.println("\n------ Starters ------");
					System.out.println("1. Chicken 65         - $220");
					System.out.println("2. Chicken Lollipop   - $260");
					System.out.println("3. Veg Manchurian     - $170");

					System.out.print("Choose Item : ");
					int starter = sc.nextInt();
					boolean validItem = true;

					switch (starter) {

					case 1:
						itemName = "Chicken 65";
						price = 220;
						break;

					case 2:

						itemName = "Chicken Lollipop ";
						price = 260;
						break;

					case 3:
						itemName = " Veg Manchurian   ";
						price = 170;
						break;
					default:
						System.out.println("Invalid Item");
						validItem = false;
					}

					if (validItem) {

						int quantity;

						while (true) {

							System.out.print("\nEnter Quantity : ");
							quantity = sc.nextInt();

							if (quantity > 0) {
								break;
							}

							System.out.println("Invalid quantity. Please enter quantity greater than 0.");
						}

						double total = price * quantity;

						grandTotal = grandTotal + total;

						bill = bill + itemName + "          " + quantity + " × " + price + " = " + total + "\n";

						System.out.print("\nDo you want to order another starters (y/n) : ");
						startersAgain = sc.next();

					} else {

						System.out.println("Please choose a valid starters.");
						startersAgain = "y";
					}
				} while (startersAgain.equalsIgnoreCase("y"));

				break;
			}

			case 2: {

				do {
					System.out.println("\n------ Biryanis ------");
					System.out.println("1. Chicken Biryani - $300");
					System.out.println("2. Mutton Biryani - $350");
					System.out.println("3. Veg Biryani - $220");
					System.out.print("Choose Item : ");
					int biryanis = sc.nextInt();
					boolean validItem = true;

					switch (biryanis) {

					case 1:

						itemName = "chicken Biryani";
						price = 300;
						break;

					case 2:
						itemName = "Mutton Biryani";
						price = 350;
						break;

					case 3:
						itemName = "Veg Biryani";
						price = 220;
						break;

					default:
						System.out.println("Invalid Item");
						validItem = false;

					}

					if (validItem) {

						int quantity;
						while (true) {
							System.out.print("\nEnter Quantity : ");
							quantity = sc.nextInt();
							if (quantity > 0) {
								break;
							}
							System.out.println("Invalid quantity. Please enter quantity greater than 0.");
						}

						double total = price * quantity;
						grandTotal = grandTotal + total;

						bill = bill + itemName + "          " + quantity + " × " + price + " = " + total + "\n";

						System.out.print("\n Do you want to order biryanis again (y/n) : ");
						biryaniAgain = sc.next();
					} else {
						System.out.println("Please choose a valid biryani.");
						biryaniAgain = "y";
					}

				} while (biryaniAgain.equalsIgnoreCase("y"));
				break;
			}

			case 3: {

				do {
					System.out.println("\n------ Meals ------");
					System.out.println("1. Veg Meals          - $180");
					System.out.println("2. Chicken Meals      - $280");
					System.out.println("3. Special Meals      - $300");

					int meals = sc.nextInt();
					boolean validItem = true;

					switch (meals) {

					case 1:
						itemName = "Veg Meals";
						price = 180;
						break;
					case 2:
						itemName = "Chicken Meals";
						price = 280;
						break;
					case 3:
						itemName = "Special Meals";
						price = 300;

						break;

					default:
						System.out.println("Invalid Item !!");
						validItem = false;

					}
					if (validItem) {
						int quantity;
						while (true) {
							System.out.print("\nEnter Quantity : ");
							quantity = sc.nextInt();
							if (quantity > 0) {
								break;
							}
							System.out.println("Invalid quantity. Please enter quantity greater than 0.");
						}

						double total = price * quantity;
						grandTotal = grandTotal + total;
						bill = bill + itemName + "          " + quantity + " × " + price + " = " + total + "\n";

						System.out.print("\n Do you want to order again (y/n) : ");
						mealsAgain = sc.next();
					} else {
						System.out.println("please choose a valiid meal.");
						mealsAgain = "y";
					}

				} while (mealsAgain.equalsIgnoreCase("y"));
				break;
			}

			case 4: {
				do {
					System.out.println("\n------ Beverages ------");
					System.out.println("1. Coke              - $40");
					System.out.println("2. Sprite            - $40");
					System.out.println("3. Lassi             - $70");

					System.out.println("Choose Item");
					int beverages = sc.nextInt();
					boolean validItem = true;

					switch (beverages) {

					case 1:
						itemName = "coke";
						price = 40;
						break;

					case 2:
						itemName = "sprite";
						price = 40;
						break;

					case 3:
						itemName = "lassi";
						price = 70;
						break;

					default:
						System.out.println("Invalid Item !!");
						validItem = false;

					}
					if (validItem) {
						int quantity;
						while (true) {
							System.out.println("Enter Quantity");
							quantity = sc.nextInt();
							if (quantity > 0) {
								break;
							}
							System.out.println("Invalid quantity. Please enter quantity greater than 0.");
						}
						double total = price * quantity;
						grandTotal = grandTotal + total;

						bill = bill + itemName + "       " + quantity + " × " + price + " = " + total + "\n";

						System.out.print("\n Do you want to order beverages again (y/n) : ");
						beveragesAgain = sc.next();

					} else {
						System.out.println("Please choose a valid beverages.");
						beveragesAgain = "y";
					}

				} while (beveragesAgain.equalsIgnoreCase("y"));

				break;

			}
			case 5: {

				do {
					System.out.println("\n------ Desserts ------");
					System.out.println("1. Gulab Jamun        - $60");
					System.out.println("2. Brownie            - $120");
					System.out.println("3. Ice Cream          - $90");

					System.out.print("Choose Item : ");
					int dessert = sc.nextInt();
					boolean validItem = true;

					switch (dessert) {
					case 1:
						itemName = "Gulab Jamun";
						price = 60;
						break;

					case 2:
						itemName = "Brownie";
						price = 120;
						break;
					case 3:
						itemName = "Ice Cream";
						price = 90;
						break;

					default:
						System.out.println("Invalid Item!!");
						validItem = false;

					}
					if (validItem) {
						int quantity;

						while (true) {
							System.out.println("\nEnter Quantity ");
							quantity = sc.nextInt();
							if (quantity > 0) {
								break;

							}
							System.out.println("Invalid quantity. Please enter quantity greater than 0.");
						}

						double total = price * quantity;
						grandTotal = grandTotal + total;

						bill = bill + itemName + "       " + quantity + " × " + price + " = " + total + "\n";

						System.out.println("do you want to order desserts again (y/n)");
						dessertsAgain = sc.next();

					} else {
						System.out.println("  please Choose Valid desserts");
						dessertsAgain = "y";

					}

				} while (dessertsAgain.equalsIgnoreCase("y"));
				break;
			}

			default:
				System.out.println("Invalid category");

			}

			System.out.print("\n Do you want to order again (yes/no) : ");
			again = sc.next();
		} while (again.equalsIgnoreCase("yes"));

		System.out.println("--------------------MY RESTAURANT--------------");
		System.out.println("---------------------- BILL -------------------");
		System.out.print(bill);
		System.out.println("-----------------------------------------------");
		System.out.println("Subtotal                          " + grandTotal);

		System.out.println("\nSelect Payment Method");
		System.out.println("1. Cash");
		System.out.println("2. UPI");
		System.out.println("3. Card");

		int payment;

		while (true) {

		    System.out.print("Enter Payment Method : ");
		    payment = sc.nextInt();

		    if (payment >= 1 && payment <= 3) {
		        break;
		    }

		    System.out.println("Invalid Payment Method. Please choose 1, 2, or 3.");
		}


		switch (payment) {

		case 1:
			System.out.println("Payment Successful through Cash.");
			break;

		case 2:
			System.out.println("Payment Successful through UPI.");
			break;

		case 3:
			System.out.println("Payment Successful through Card.");
			break;

		default:
			System.out.println("Invalid Payment Method.");
		}

		System.out.println("thank you visit again!!");
		sc.close();
	}
}