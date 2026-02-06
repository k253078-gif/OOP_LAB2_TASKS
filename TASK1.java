package TASK1;

import java.util.Scanner;

public class TASK1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double subTotal = 0.0;
        String choice;

        System.out.println("Enter Items:");

        do {
            System.out.println("Enter Item Name:");
            String itemName = sc.nextLine();

            System.out.println("Enter Price:");
            double itemPrice = sc.nextDouble();
            sc.nextLine(); // consume newline

            subTotal += itemPrice;

            System.out.println("Do you want to stop? (y/Y to stop) or press any key to continue!");
            choice = sc.nextLine();

        } while (!(choice.equals("y") || choice.equals("Y")));

        double discountPercent = 10;
        double taxPercent = 5;

        double discountAmount = subTotal * discountPercent / 100;
        double totalAfterDiscount = subTotal - discountAmount;
        double taxAmount = totalAfterDiscount * taxPercent / 100;
        double finalBill = totalAfterDiscount + taxAmount;

        System.out.println("\nINVOICE");
        System.out.printf("Subtotal: $%.2f%n", subTotal);
        System.out.println("Discount percent: " + discountPercent + "%");
        System.out.printf("Discount amount: $%.2f%n", discountAmount);
        System.out.printf("Total before tax: $%.2f%n", totalAfterDiscount);
        System.out.println("Tax percent: " + taxPercent + "%");
        System.out.printf("Tax amount: $%.2f%n", taxAmount);
        System.out.printf("Final Bill: $%.2f%n", finalBill);

        sc.close();
    }
}
