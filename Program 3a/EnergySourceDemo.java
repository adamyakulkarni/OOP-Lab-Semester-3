import java.util.Scanner;

abstract class EnergySource {
    protected int sourceID;
    protected String sourceName;
    protected double energyGenerated;

    public EnergySource(int sourceID, String sourceName, double energyGenerated) {
        this.sourceID = sourceID;
        this.sourceName = sourceName;
        this.energyGenerated = energyGenerated;
    }

    public abstract double calculateEfficiency();

    public void displayDetails() {
        System.out.println("Source ID        : " + sourceID);
        System.out.println("Source Name      : " + sourceName);
        System.out.printf("Energy Generated : %.2f kWh%n", energyGenerated);
        System.out.printf("Efficiency       : %.2f%%%n", calculateEfficiency());
    }
}

class SolarEnergy extends EnergySource {
    private static final double SOLAR_MAX_CAPACITY = 5000.0;

    public SolarEnergy(int sourceID, String sourceName, double energyGenerated) {
        super(sourceID, sourceName, energyGenerated);
    }

    @Override
    public double calculateEfficiency() {
        return (energyGenerated / SOLAR_MAX_CAPACITY) * 100.0;
    }
}

class WindEnergy extends EnergySource {
    private static final double WIND_MAX_CAPACITY = 8000.0;

    public WindEnergy(int sourceID, String sourceName, double energyGenerated) {
        super(sourceID, sourceName, energyGenerated);
    }

    @Override
    public double calculateEfficiency() {
        return (energyGenerated / WIND_MAX_CAPACITY) * 100.0;
    }
}

public class EnergySourceDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Solar Energy Details:");
        System.out.print("Enter Source ID: ");
        int solarId = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Source Name: ");
        String solarName = sc.nextLine();
        System.out.print("Enter Energy Generated (kWh): ");
        double solarEnergy = sc.nextDouble();

        System.out.println("\nEnter Wind Energy Details:");
        System.out.print("Enter Source ID: ");
        int windId = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Source Name: ");
        String windName = sc.nextLine();
        System.out.print("Enter Energy Generated (kWh): ");
        double windEnergy = sc.nextDouble();

        EnergySource sourceRef;

        System.out.println("\nSolar Energy Report:");
        sourceRef = new SolarEnergy(solarId, solarName, solarEnergy);
        sourceRef.displayDetails();

        System.out.println("\nWind Energy Report:");
        sourceRef = new WindEnergy(windId, windName, windEnergy);
        sourceRef.displayDetails();

        sc.close();
    }
}
