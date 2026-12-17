import java.util.InputMismatchException;
import java.util.Scanner;

class SeatAlreadyBookedException extends Exception {
    public SeatAlreadyBookedException(String message) {
        super(message);
    }
}

class Reservation {
    private static final int TOTAL_SEATS = 10;
    private final boolean[] seats = new boolean[TOTAL_SEATS];
    private final String[] passengerNames = new String[TOTAL_SEATS];

    public void displayAvailableSeats() {
        System.out.print("Seat Status (1-" + TOTAL_SEATS + "): ");
        for (int i = 0; i < TOTAL_SEATS; i++) {
            System.out.print((i + 1) + (seats[i] ? "[Booked] " : "[Free] "));
        }
        System.out.println();
    }

    public void reserveSeat(int seatNumber, String passengerName) throws SeatAlreadyBookedException {
        if (seatNumber < 1 || seatNumber > TOTAL_SEATS) {
            throw new IllegalArgumentException(
                "Invalid seat number: " + seatNumber + ". Valid range is 1 to " + TOTAL_SEATS + "."
            );
        }

        int index = seatNumber - 1;
        if (seats[index]) {
            throw new SeatAlreadyBookedException(
                "Seat " + seatNumber + " is already booked by " + passengerNames[index] + "."
            );
        }

        seats[index] = true;
        passengerNames[index] = passengerName;
        System.out.println("Reservation confirmed! Seat " + seatNumber + " booked for " + passengerName + ".");
    }
}

public class RailwayReservationDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Reservation reservation = new Reservation();

        System.out.print("Enter number of reservation attempts: ");
        int attempts = 0;
        try {
            attempts = sc.nextInt();
            sc.nextLine();
        } catch (InputMismatchException e) {
            System.out.println("Invalid count entered. Exiting.");
            sc.close();
            return;
        }

        for (int i = 1; i <= attempts; i++) {
            System.out.println("\nTransaction " + i + ":");
            reservation.displayAvailableSeats();
            boolean transactionSuccess = false;

            try {
                System.out.print("Enter Seat Number (1-10): ");
                int seatNo = sc.nextInt();
                sc.nextLine();

                System.out.print("Enter Passenger Name: ");
                String name = sc.nextLine();

                reservation.reserveSeat(seatNo, name);
                transactionSuccess = true;
            } catch (InputMismatchException e) {
                System.out.println("Input Error: Please enter a valid numeric seat number.");
                sc.nextLine();
            } catch (SeatAlreadyBookedException e) {
                System.out.println("Booking Error: " + e.getMessage());
            } catch (IllegalArgumentException e) {
                System.out.println("Validation Error: " + e.getMessage());
            } finally {
                System.out.println("Transaction " + i + " status: "
                        + (transactionSuccess ? "COMPLETED SUCCESSFULLY." : "COMPLETED WITH ERRORS."));
            }
        }

        sc.close();
    }
}
