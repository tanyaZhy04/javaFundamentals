package finalProject;

import java.util.Arrays;
import java.util.Scanner;

public class CinemaRoomManager {

    public static final Scanner SCANNER = new Scanner(System.in);
    private static final String SEAT_IS_AVAILABLE = "S";
    private static final String SEAT_IS_BOUGHT = "B";
    private static final int STANDARD_SEAT_PRICE = 10;
    private static final int DISCOUNT_SEAT_PRICE = 8;

    private final int numberOfRows;
    private final int numberOfSeatsInRow;
    private final int overallNumberOfSeats;
    private final int totalIncome;
    private int income = 0;
    private String[][] seats;

    private CinemaRoomManager(int numberOfRows, int numberOfSeatsInRow) {
        this.numberOfRows = numberOfRows;
        this.numberOfSeatsInRow = numberOfSeatsInRow;
        overallNumberOfSeats = numberOfRows * numberOfSeatsInRow;
        totalIncome = countTotalIncome();
        fillTheRoom();
    }

    //Create new cinema room with given dimensions
    public static CinemaRoomManager createCinemaRoom() {
        int rows = 0, seats = 0;
        System.out.println("Creating new cinema room.");
        System.out.println("Enter the number of rows:");
        rows = inputValue("^\s*[1-9]\s*$", 9);
        System.out.println("Enter the number of seats in each row:");
        seats = inputValue("^\s*[1-9]\s*$", 9);
        return new CinemaRoomManager(rows, seats);
    }

    //Output user menu
    public static void showTheMenu(CinemaRoomManager room) {
        int input;
        while (true) {
            System.out.println("""
                                        
                    1. Show the seats
                    2. Buy a ticket
                    3. Statistics
                    0. Exit""");
            input = inputValue("^\s*[0-3]\s*$", 3);
            switch (input) {
                case 1 -> room.printSeatsStatus();
                case 2 -> room.buyingTickets();
                case 3 -> room.calculateStatistics();
                case 0 -> {
                    return;
                }
            }
        }
    }

    //Output seats status: available or bought
    private void printSeatsStatus() {
        System.out.printf("""
                                
                Overall number of seats: %d;
                S (available seats): %d;
                B (bought seats): %d;
                """, overallNumberOfSeats, countSeats(SEAT_IS_AVAILABLE), countSeats(SEAT_IS_BOUGHT));
        System.out.println("Cinema room seats: ");
        for (int i = 0; i <= numberOfRows; i++) {
            for (int j = 0; j <= numberOfSeatsInRow; j++) {
                System.out.print(seats[i][j] + " ");
            }
            System.out.println();
        }
    }

    private void buyingTickets() {
        int row = 0, seat = 0, ticketPrice;
        System.out.println("\nBuying a ticket:");
        while (true) {
            System.out.println("Enter a row number:");
            row = inputValue("^\s*[1-" + numberOfRows + "]\s*$", numberOfRows);
            System.out.println("Enter a seat number in that row:");
            seat = inputValue("^\s*[1-" + numberOfSeatsInRow + "]\s*$", numberOfSeatsInRow);
            if (seats[row][seat].equals(SEAT_IS_BOUGHT)) {
                System.out.println("This seat is occupied, choose another one:");
            } else break;
        }
        ticketPrice = countTicketPrice(row);
        System.out.println("Ticket price: $" + ticketPrice);
        seats[row][seat] = SEAT_IS_BOUGHT;
        income += ticketPrice;
    }

    private void calculateStatistics() {
        int numberOfPurchasedTickets = countSeats(SEAT_IS_BOUGHT);
        System.out.printf("""
                                
                Number of purchased tickets: %d;
                Percentage: %.2f%%;
                Current income: $%d;
                Total income: $%d;
                """, numberOfPurchasedTickets, (numberOfPurchasedTickets * 100.) / overallNumberOfSeats, income, totalIncome);
    }

    //Check if input value corresponds to requirements
    private static int inputValue(String regex, int limit) {
        String line;
        while (true) {
            line = SCANNER.nextLine();
            if (line.matches(regex)) {
                return Integer.parseInt(line.trim());
            } else System.out.println("Incorrect number format! Please enter number from 1 to " + limit);
        }
    }

    //Fill new cinema room with empty seats
    private void fillTheRoom() {
        seats = new String[numberOfRows + 1][numberOfSeatsInRow + 1];
        for (int i = 0; i < seats.length; i++) {
            for (int j = 0; j < seats[i].length; j++) {
                seats[i][j] = (i == 0 || j == 0) ? "" + (i + j) : SEAT_IS_AVAILABLE;
            }
        }
        seats[0][0] = " ";
    }

    //Count number of seats of given status(available or bought)
    private int countSeats(String seatStatus) {
        return (int) Arrays.stream(seats).flatMap(Arrays::stream).filter(c -> c.equals(seatStatus)).count();
    }

    private int countTicketPrice(int row) {
        return overallNumberOfSeats < 60 ? STANDARD_SEAT_PRICE : row <= numberOfRows / 2 ? STANDARD_SEAT_PRICE : DISCOUNT_SEAT_PRICE;
    }

    private int countTotalIncome() {
        int half = numberOfRows / 2;
        int priceOfSeatsInColumn = overallNumberOfSeats < 60 ? numberOfRows * STANDARD_SEAT_PRICE : (half * STANDARD_SEAT_PRICE + (numberOfRows - half) * DISCOUNT_SEAT_PRICE);
        return priceOfSeatsInColumn * numberOfSeatsInRow;
    }
}
