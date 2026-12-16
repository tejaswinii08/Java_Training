
import java.util.Scanner;

public class MovieTicketBooking {

    static Scanner sc = new Scanner(System.in);

    static String[] movies = {
        "Avatar 3",
        "Avengers",
        "Interstellar",
        "Leo"
    };

    static int[] prices = {200, 180, 150, 160};

    static int availableSeats = 50;

    // Method to display movies
    static void displayMovies() {
        System.out.println("\n----- AVAILABLE MOVIES -----");

        for (int i = 0; i < movies.length; i++) {
            System.out.println((i + 1) + ". " + movies[i]
                    + " - Rs." + prices[i]);
        }
    }

    // Method to display show timings
    static void displayTimings() {
        System.out.println("\n----- SHOW TIMINGS -----");
        System.out.println("1. 10:00 AM");
        System.out.println("2. 1:00 PM");
        System.out.println("3. 4:00 PM");
        System.out.println("4. 7:00 PM");
    }

    // Method to book tickets
    static void bookTickets() {

        displayMovies();

        System.out.print("\nSelect a movie (1-4): ");
        int movieChoice = sc.nextInt();

        if (movieChoice < 1 || movieChoice > movies.length) {
            System.out.println("Invalid movie selection!");
            return;
        }

        displayTimings();

        System.out.print("\nSelect show timing (1-4): ");
        int timeChoice = sc.nextInt();

        if (timeChoice < 1 || timeChoice > 4) {
            System.out.println("Invalid timing!");
            return;
        }

        System.out.println("\nAvailable seats: " + availableSeats);

        System.out.print("Enter number of tickets: ");
        int tickets = sc.nextInt();

        if (tickets <= 0) {
            System.out.println("Enter a valid ticket quantity!");
            return;
        }

        if (tickets > availableSeats) {
            System.out.println("Sorry! Not enough seats available.");
            return;
        }

        int total = tickets * prices[movieChoice - 1];

        availableSeats = availableSeats - tickets;

        System.out.println("\n----- BOOKING CONFIRMED -----");
        System.out.println("Movie: " + movies[movieChoice - 1]);

        String[] timings = {
            "10:00 AM", "1:00 PM", "4:00 PM", "7:00 PM"
        };

        System.out.println("Show Time: " + timings[timeChoice - 1]);
        System.out.println("Tickets: " + tickets);
        System.out.println("Price per Ticket: Rs."
                + prices[movieChoice - 1]);
        System.out.println("Total Amount: Rs." + total);
        System.out.println("Remaining Seats: " + availableSeats);
        System.out.println("-----------------------------");
    }

    // Method to display available seats
    static void displaySeats() {
        System.out.println("\nAvailable Seats: " + availableSeats);
    }

    // Main method
    public static void main(String[] args) {

        int choice;

        System.out.println("================================");
        System.out.println("     MOVIE TICKET BOOKING");
        System.out.println("================================");

        do {
            System.out.println("\n1. View Movies");
            System.out.println("2. View Show Timings");
            System.out.println("3. Book Tickets");
            System.out.println("4. Check Available Seats");
            System.out.println("5. Exit");

            System.out.print("\nEnter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    displayMovies();
                    break;

                case 2:
                    displayTimings();
                    break;

                case 3:
                    bookTickets();
                    break;

                case 4:
                    displaySeats();
                    break;

                case 5:
                    System.out.println("Thank you for using our system!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 5);

        sc.close();
    }
}
