package com.moviebox;

public class Payment {

    public boolean process() {

        System.out.println("1. Card");
        System.out.println("2. UPI");
        System.out.print("Choose Payment: ");

        int choice = InputHelper.getInt();

        if (choice == 1 || choice == 2) {
            System.out.println("Payment Successful!");
            return true;
        }

        System.out.println("Payment Failed!");
        return false;
    }
}