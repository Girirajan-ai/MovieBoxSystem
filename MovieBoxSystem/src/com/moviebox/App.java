package com.moviebox;

public class App {

    private UserManager userManager = new UserManager();

    public void start() {

        while (true) {

            Menu.showMainMenu();
            int choice = InputHelper.getInt();

            switch (choice) {
                case 1:
                    User user = userManager.login();
                    if (user != null) {
                        MovieFlow flow = new MovieFlow(user);
                        flow.start();
                    }
                    break;

                case 2:
                    userManager.register();
                    break;

                case 3:
                    System.out.println("Thank You!");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}