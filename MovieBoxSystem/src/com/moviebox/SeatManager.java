package com.moviebox;


public class SeatManager {

    private Seat[][] seats = new Seat[5][5];

    public SeatManager() {
        for (int i = 0; i < 5; i++)
            for (int j = 0; j < 5; j++)
                seats[i][j] = new Seat();
    }

    public int bookSeats(int price) {

        int total = 0;

        while (true) {

            displaySeats();

            System.out.print("Row (1-5): ");
            int r = InputHelper.getInt() - 1;

            System.out.print("Column (1-5): ");
            int c = InputHelper.getInt() - 1;

            if (!seats[r][c].isBooked()) {
                seats[r][c].book();
                total += price;
                System.out.println("Seat Booked!");
            } else {
                System.out.println("Already Booked!");
            }

            System.out.print("Book More? (1-Yes / 2-No): ");
            if (InputHelper.getInt() == 2)
                break;
        }

        return total;
    }

    public void displaySeats() {
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                if (seats[i][j].isBooked())
                    System.out.print(" X ");
                else
                    System.out.print(" O ");
            }
            System.out.println();
        }
    }
}