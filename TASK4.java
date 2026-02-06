package TASK4;

import java.util.Scanner;

public class TASK4 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();

        int pass = 0, fail = 0;
        double total = 0;

        for (int i = 1; i <= n; i++) {
            System.out.print("Enter marks for student " + i + ": ");
            int marks = sc.nextInt();
            total += marks;

            if (marks >= 60)
                pass++;
            else
                fail++;
        }

        double average = total / n;

        System.out.println("\n--- Result Summary ---");
        System.out.println("Average Marks: " + average);
        System.out.println("Students Passed: " + pass);
        System.out.println("Students Failed: " + fail);

        sc.close();
    }
}
