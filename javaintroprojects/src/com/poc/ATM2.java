package com.poc;



import java.util.Scanner;

public class ATM2 {

    int pin = 1234;
    double balance = 30000;
    double dailyLimit = 10000;

    int balanceCheckCount = 0;
     int balanceCheck= 2;

    Scanner sc = new Scanner(System.in);

    
    void showBalance() {

        if (balanceCheckCount < balanceCheck) {

            System.out.println("Current Balance : " + balance);
            balanceCheckCount++;

            System.out.println("Balance checked " + balanceCheckCount + " today.");

        } else {

            System.out.println("Balance check limit reached for today.");
        }
    }

   
    void withdraw() {

        System.out.print("Enter Withdrawal Amount : ");
        double amount = sc.nextDouble();

        if (amount <= dailyLimit) {

            if (amount <= balance) {

                balance -= amount;
                dailyLimit -= amount;

                System.out.println("Withdrawal Successful");
                System.out.println("Remaining Balance : " + balance);
                System.out.println("Remaining Daily Limit : " + dailyLimit);

            } else {

                System.out.println("Insufficient Balance");
            }

        } else {

            System.out.println("Daily Withdrawal Limit Exceeded");
        }
    }

   
    void deposit() {

        System.out.print("Enter Deposit Amount : ");
        double amount = sc.nextDouble();

        balance += amount;

        System.out.println("Deposit Successful");
        System.out.println("Current Balance : " + balance);
    }

  
    void checkDailyLimit() {

        System.out.println("Remaining Daily Withdrawal Limit : " + dailyLimit);
    }

    public static void main(String[] args) {

        ATM2 atm = new ATM2();

        System.out.print("Enter ATM PIN : ");
        int enteredPin = atm.sc.nextInt();

        if (enteredPin == atm.pin) {

            System.out.println("PIN Verified Successfully");

            int choice;

            do {

                System.out.println("**********ATM MENU***************");
                System.out.println("1. Show Balance");
                System.out.println("2. Withdraw");
                System.out.println("3. Deposit");
                System.out.println("4. Check Daily Withdrawal Limit");
                System.out.println("5. Exit");
                System.out.print("Enter Your Choice : ");

                choice = atm.sc.nextInt();

                switch (choice) {

                case 1:
                    atm.showBalance();
                    break;

                case 2:
                    atm.withdraw();
                    break;

                case 3:
                    atm.deposit();
                    break;

                case 4:
                    atm.checkDailyLimit();
                    break;

                case 5:
                    System.out.println("Thank You for Using Our ATM");
                    break;

                default:
                    System.out.println("Invalid Choice! Please Try Again.");
                }

            } while (choice != 5);

        } else {

            System.out.println("Invalid PIN");
        }

        atm.sc.close();
    }
}