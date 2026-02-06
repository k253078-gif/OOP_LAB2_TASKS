package TASK5;

import java.util.Scanner;

public class TASK5 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String correctUser = "WASI";
        String correctPass = "1234";

        System.out.print("Enter username: ");
        String user = sc.nextLine();

        System.out.print("Enter password: ");
        String pass = sc.nextLine();

        double balance = 1000; // starting balance

        if (user.equals(correctUser) && pass.equals(correctPass)) {
            char again;
            do {
                System.out.println("\n** Welcome to Bank of Pakistan **");
                System.out.println("1. Deposit Money");
                System.out.println("2. Withdraw Amount");
                System.out.println("3. Account Status");
                System.out.print("Select your choice: ");
                int choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        System.out.print("Enter amount to deposit: ");
                        double deposit = sc.nextDouble();
                        balance += deposit;
                        System.out.println("Amount deposited successfully!");
                        break;

                    case 2:
                        System.out.print("Enter amount to withdraw: ");
                        double withdraw = sc.nextDouble();
                        if (withdraw <= balance) {
                            balance -= withdraw;
                            System.out.println("Withdrawal successful!");
                        } else {
                            System.out.println("Insufficient balance!");
                        }
                        break;

                    case 3:
                        System.out.println("Current Balance: " + balance);
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }

                System.out.print("Do you want to continue? (y/Y): ");
                again = sc.next().charAt(0);

            } while (again == 'y' || again == 'Y');
        } else {
            System.out.println("Invalid username or password!");
        }

        sc.close();
    }
}
