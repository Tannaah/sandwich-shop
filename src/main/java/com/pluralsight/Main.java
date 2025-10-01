package com.pluralsight;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        //Establish the known values
        double regular_price = 5.45;
        double large_price = 8.95;
        float discount_student_percent = 0.10f;
        float discount_senior_percent = 0.20f;

        //Prompt the user for unknown values. Figure out the size and how old they are
        System.out.println("Please choose which size sandwich you'd like");
        System.out.println("1. Regular: base price: $5.45");
        System.out.println("2. Large: base price: $8.95");
        System.out.print("Choose between 1 or 2: ");
        int user_input = scanner.nextInt();

        System.out.println("Now, please enter your age:");
        int user_age = scanner.nextInt();

        //Identify the base price of the sandwich
        double subtotal;
        if (user_input == 1) {
            subtotal = regular_price;
        }
        else{
            subtotal = large_price;
        }
        //Identify if user is eligible for discount
        double percent_discount;
        if (user_age <= 17) {
            percent_discount = discount_student_percent;
        } else if (user_age >= 65) {
            percent_discount = discount_senior_percent;
        }
        else{
            percent_discount = 0;
        }

        //Calculate the discount
        double discount_amount = subtotal * percent_discount;
        //Calculate total due
        double totaldue = subtotal - discount_amount;
        //Display the results.
        // Size of sandwich ordered, and the price of it.
        // Was a discount applied?
        // what was the total?
        System.out.printf("Subtotal: $%.2f\n", subtotal);
        System.out.printf("Discount: $%.2f\n", percent_discount);
        System.out.printf("Total Due: $%.2f\n", totaldue);
    }
}