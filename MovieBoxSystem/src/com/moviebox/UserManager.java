package com.moviebox;

import java.util.ArrayList;

public class UserManager {

    private ArrayList<User> users = new ArrayList<>();

    // REGISTER
    public void register() {

        System.out.print("Enter Name: ");
        String name = InputHelper.getString();

        System.out.print("Enter Email: ");
        String email = InputHelper.getString();

        System.out.print("Enter Password: ");
        String password = InputHelper.getString();

        users.add(new User(name, email, password));
        System.out.println("Registration Successful!");
    }

    // LOGIN
    public User login() {

        System.out.print("Enter Email: ");
        String email = InputHelper.getString();

        System.out.print("Enter Password: ");
        String password = InputHelper.getString();

        for (User u : users) {

            System.out.println("DEBUG Stored Email: " + u.getEmail());
            System.out.println("DEBUG Stored Password: " + u.getPassword());

            if (u.getEmail().equalsIgnoreCase(email)
                    && u.getPassword().equals(password)) {

                System.out.println("Welcome " + u.getName());
                return u;
            }
        }

        System.out.println("Invalid Login!");
        return null;
    }
}