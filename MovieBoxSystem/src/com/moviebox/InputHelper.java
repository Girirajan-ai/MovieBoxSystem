package com.moviebox;

import java.util.Scanner;

public class InputHelper {

    private static Scanner sc = new Scanner(System.in);

    public static int getInt() {
        int num = sc.nextInt();
        sc.nextLine();  // clear newline
        return num;
    }

    public static String getString() {
        return sc.nextLine();
    }
}