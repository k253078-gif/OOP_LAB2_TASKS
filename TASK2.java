package TASK2;

import java.util.Scanner;

public class TASK2 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int num, evenSum = 0, oddSum = 0;

        System.out.println("Enter numbers between 1 and 100 (enter 0 to stop):");

        while (true) {
            num = sc.nextInt();

            if (num == 0)
                break;

            if (num % 2 == 0)
                evenSum += num;
            else
                oddSum += num;
        }

        System.out.println("Sum of even numbers: " + evenSum);
        System.out.println("Sum of odd numbers: " + oddSum);

        sc.close();
    }
}
