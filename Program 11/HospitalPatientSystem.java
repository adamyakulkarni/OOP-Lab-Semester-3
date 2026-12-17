import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

class PatientRecord<T1, T2> {
    private static class Entry<K, V> {
        final K patientID;
        final V doctorAssigned;

        Entry(K patientID, V doctorAssigned) {
            this.patientID = patientID;
            this.doctorAssigned = doctorAssigned;
        }
    }

    private final String categoryLabel;
    private final List<Entry<T1, T2>> records = new ArrayList<>();

    public PatientRecord(String categoryLabel) {
        this.categoryLabel = categoryLabel;
    }

    public void addRecord(T1 patientID, T2 doctorAssigned) {
        records.add(new Entry<>(patientID, doctorAssigned));
        System.out.println("Record added -> Patient ID: " + patientID + ", Doctor: " + doctorAssigned);
    }

    public void displayRecord() {
        System.out.println("\n" + categoryLabel + ":");
        if (records.isEmpty()) {
            System.out.println("No patient records available.");
            return;
        }
        for (int i = 0; i < records.size(); i++) {
            Entry<T1, T2> entry = records.get(i);
            System.out.println((i + 1) + ". Patient ID: " + entry.patientID
                    + " | Doctor Assigned: " + entry.doctorAssigned);
        }
    }
}

public class HospitalPatientSystem {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        PatientRecord<String, String> alphaNumericRecords =
                new PatientRecord<>("Alphanumeric Patient ID Records");

        PatientRecord<String, String> numericStringRecords =
                new PatientRecord<>("Numeric (String) Patient ID Records");

        System.out.print("Enter number of alphanumeric patient records: ");
        int alphaCount = Integer.parseInt(br.readLine().trim());
        for (int i = 1; i <= alphaCount; i++) {
            System.out.println("\nAlphanumeric Record " + i + ":");
            System.out.print("Enter Alphanumeric Patient ID (e.g., PAT101A): ");
            String patientId = br.readLine().trim();

            System.out.print("Enter Doctor Assigned: ");
            String doctorName = br.readLine().trim();

            alphaNumericRecords.addRecord(patientId, doctorName);
        }

        System.out.print("\nEnter number of numeric (string) patient records: ");
        int numCount = Integer.parseInt(br.readLine().trim());
        for (int i = 1; i <= numCount; i++) {
            System.out.println("\nNumeric Record " + i + ":");
            System.out.print("Enter Numeric Patient ID (e.g., 1042): ");
            String patientId = br.readLine().trim();

            System.out.print("Enter Doctor Assigned: ");
            String doctorName = br.readLine().trim();

            numericStringRecords.addRecord(patientId, doctorName);
        }

        System.out.println("\nHospital Patient Records:");
        alphaNumericRecords.displayRecord();
        numericStringRecords.displayRecord();
    }
}
