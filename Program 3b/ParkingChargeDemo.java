import java.util.Scanner;

interface ParkingCharge {
    double calculateCharge();
    void displayParkingDetails();

    default void printReceiptHeader() {
        System.out.println("Parking Charge Receipt:");
    }

    static double computeTieredFee(int hours, double baseRate, double extraRate) {
        if (hours <= 0) {
            return 0.0;
        }
        if (hours <= 2) {
            return hours * baseRate;
        }
        return (2 * baseRate) + ((hours - 2) * extraRate);
    }
}

class VehicleParking {
    protected String vehicleNumber;
    protected String vehicleType;
    protected int parkingHours;

    public VehicleParking(String vehicleNumber, String vehicleType, int parkingHours) {
        this.vehicleNumber = vehicleNumber;
        this.vehicleType = vehicleType;
        this.parkingHours = parkingHours;
    }

    public void displayVehicleInfo() {
        System.out.println("Vehicle Number : " + vehicleNumber);
        System.out.println("Vehicle Type   : " + vehicleType);
        System.out.println("Parking Hours  : " + parkingHours + " hr(s)");
    }
}

class TwoWheeler extends VehicleParking implements ParkingCharge {
    public TwoWheeler(String vehicleNumber, int parkingHours) {
        super(vehicleNumber, "Two Wheeler", parkingHours);
    }

    @Override
    public double calculateCharge() {

        return ParkingCharge.computeTieredFee(parkingHours, 20.0, 10.0);
    }

    @Override
    public void displayParkingDetails() {
        printReceiptHeader();
        displayVehicleInfo();
        System.out.printf("Total Charge   : Rs. %.2f%n", calculateCharge());
    }
}

class FourWheeler extends VehicleParking implements ParkingCharge {
    public FourWheeler(String vehicleNumber, int parkingHours) {
        super(vehicleNumber, "Four Wheeler", parkingHours);
    }

    @Override
    public double calculateCharge() {

        return ParkingCharge.computeTieredFee(parkingHours, 50.0, 30.0);
    }

    @Override
    public void displayParkingDetails() {
        printReceiptHeader();
        displayVehicleInfo();
        System.out.printf("Total Charge   : Rs. %.2f%n", calculateCharge());
    }
}

public class ParkingChargeDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Two-Wheeler Details:");
        System.out.print("Enter Vehicle Number: ");
        String twoNum = sc.nextLine();
        System.out.print("Enter Parking Hours: ");
        int twoHours = sc.nextInt();
        sc.nextLine();

        System.out.println("\nEnter Four-Wheeler Details:");
        System.out.print("Enter Vehicle Number: ");
        String fourNum = sc.nextLine();
        System.out.print("Enter Parking Hours: ");
        int fourHours = sc.nextInt();

        ParkingCharge chargeRef;

        System.out.println();
        chargeRef = new TwoWheeler(twoNum, twoHours);
        chargeRef.displayParkingDetails();

        System.out.println();
        chargeRef = new FourWheeler(fourNum, fourHours);
        chargeRef.displayParkingDetails();

        sc.close();
    }
}
