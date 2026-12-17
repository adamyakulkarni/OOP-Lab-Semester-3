class BusReservation {
    private boolean isSeatBooked = false;
    private final String seatNumber = "A1";

    public void bookSeatUnsafe(String customerName) {
        System.out.println(customerName + " is checking availability for seat " + seatNumber + "...");

        if (!isSeatBooked) {
            try {

                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

            isSeatBooked = true;
            System.out.println("SUCCESS: " + customerName + " booked seat " + seatNumber + ".");
        } else {
            System.out.println("FAILED: Seat " + seatNumber + " is already booked. Sorry, " + customerName + ".");
        }
    }

    public synchronized void bookSeatSafe(String customerName) {
        System.out.println(customerName + " is checking availability for seat " + seatNumber + "...");

        if (!isSeatBooked) {
            try {

                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

            isSeatBooked = true;
            System.out.println("SUCCESS: " + customerName + " booked seat " + seatNumber + ".");
        } else {
            System.out.println("FAILED: Seat " + seatNumber + " is already booked. Sorry, " + customerName + ".");
        }
    }
}

public class BusReservationSimulation {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== CASE 1: WITHOUT SYNCHRONIZATION (Race Condition) ===");
        BusReservation unsafeBus = new BusReservation();

        Thread c1 = new Thread(() -> unsafeBus.bookSeatUnsafe("Customer 1"));
        Thread c2 = new Thread(() -> unsafeBus.bookSeatUnsafe("Customer 2"));
        Thread c3 = new Thread(() -> unsafeBus.bookSeatUnsafe("Customer 3"));

        c1.start();
        c2.start();
        c3.start();

        c1.join();
        c2.join();
        c3.join();

        System.out.println("\n=== CASE 2: WITH SYNCHRONIZATION (Thread-Safe) ===");
        BusReservation safeBus = new BusReservation();

        Thread s1 = new Thread(() -> safeBus.bookSeatSafe("Customer 1"));
        Thread s2 = new Thread(() -> safeBus.bookSeatSafe("Customer 2"));
        Thread s3 = new Thread(() -> safeBus.bookSeatSafe("Customer 3"));

        s1.start();
        s2.start();
        s3.start();

        s1.join();
        s2.join();
        s3.join();
    }
}
