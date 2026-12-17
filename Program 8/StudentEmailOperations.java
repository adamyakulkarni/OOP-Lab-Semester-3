import java.util.Scanner;

public class StudentEmailOperations {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        final String validDomain = "bmsce.ac.in";

        System.out.print("Enter the student's email address: ");
        String rawEmail = scanner.nextLine();

        String trimmedEmail = rawEmail.trim();
        System.out.println("\n1. Trimmed Email (leading/trailing spaces removed): \"" + trimmedEmail + "\"");

        System.out.println("2. Length of Email (raw): " + rawEmail.length()
                + " | Length (trimmed): " + trimmedEmail.length());

        int atIndex = trimmedEmail.indexOf('@');
        if (atIndex > 0 && atIndex < trimmedEmail.length() - 1) {
            String username = trimmedEmail.substring(0, atIndex);
            String domain = trimmedEmail.substring(atIndex + 1);

            System.out.println("3. Username: " + username);
            System.out.println("4. Domain Name: " + domain);

            if (domain.equalsIgnoreCase(validDomain)) {
                System.out.println("   Domain Verification: Valid BMSCE institutional email.");
            } else {
                System.out.println("   Domain Verification: Does NOT belong to " + validDomain + ".");
            }
        } else {
            System.out.println("3 & 4. Invalid email format (missing or misplaced '@').");
        }

        String lowerEmail = trimmedEmail.toLowerCase();
        System.out.println("5. Lowercase Email: " + lowerEmail);

        System.out.print("\nEnter a prefix to check (e.g., registration number or name): ");
        String prefix = scanner.nextLine().trim();
        if (lowerEmail.startsWith(prefix.toLowerCase())) {
            System.out.println("6. Prefix Check: Email starts with \"" + prefix + "\".");
        } else {
            System.out.println("6. Prefix Check: Email does NOT start with \"" + prefix + "\".");
        }

        boolean endsWithDomain = lowerEmail.endsWith(validDomain);
        System.out.println("7. Ends with \"" + validDomain + "\": " + endsWithDomain);

        String updatedEmail = lowerEmail.replace(validDomain, "cse.bmsce.ac.in");
        System.out.println("8. Updated Departmental Email: " + updatedEmail);

        System.out.print("\nEnter a character or sequence to search (e.g., cse or 2025): ");
        String sequence = scanner.nextLine().trim();
        boolean containsSeq = lowerEmail.contains(sequence.toLowerCase());
        System.out.println("9. Contains \"" + sequence + "\": " + containsSeq);

        System.out.print("\nEnter a second email address to compare: ");
        String secondEmail = scanner.nextLine().trim();
        if (trimmedEmail.equalsIgnoreCase(secondEmail)) {
            System.out.println("10. Comparison Result: Both email addresses are identical (ignoring case).");
        } else {
            System.out.println("10. Comparison Result: The email addresses are different.");
        }

        scanner.close();
    }
}
