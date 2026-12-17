import java.util.Scanner;

enum Result {
    PASS("Cleared the examination"),
    FAIL("Did not meet minimum passing marks"),
    ABSENT("Student was absent for the examination");

    private final String remarks;

    Result(String remarks) {
        this.remarks = remarks;
    }

    public String getRemarks() {
        return remarks;
    }
}

class Student {
    private String usn;
    private String name;
    private Integer marks;
    private Result resultStatus;

    public Student(String usn, String name, int rawMarks) {
        this.usn = usn;
        this.name = name;
        this.marks = rawMarks;
        this.resultStatus = evaluateResult(this.marks);
    }

    private Result evaluateResult(Integer boxedMarks) {
        int score = boxedMarks;
        if (score == -1) {
            return Result.ABSENT;
        } else if (score >= 40) {
            return Result.PASS;
        } else {
            return Result.FAIL;
        }
    }

    public Integer getMarks() {
        return marks;
    }

    public Result getResultStatus() {
        return resultStatus;
    }

    public void displayResult() {

        int unboxedMarks = marks;
        System.out.println("USN           : " + usn);
        System.out.println("Name          : " + name);
        System.out.println("Marks (Boxed) : " + marks
                + (unboxedMarks == -1 ? " (Absent)" : " / 100"));
        System.out.println("Result Status : " + resultStatus + " (" + resultStatus.getRemarks() + ")");
    }
}

public class ExamResultSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        sc.nextLine();

        Student[] students = new Student[n];
        int totalPresentMarks = 0;
        int presentCount = 0;

        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details of Student " + (i + 1) + ":");
            System.out.print("Enter USN: ");
            String usn = sc.nextLine();

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Marks (0-100, or -1 if Absent): ");
            int rawMarks = sc.nextInt();
            sc.nextLine();

            students[i] = new Student(usn, name, rawMarks);

            if (students[i].getResultStatus() != Result.ABSENT) {
                totalPresentMarks += students[i].getMarks();
                presentCount++;
            }
        }

        System.out.println("\nOnline Examination Result Sheet:");
        for (int i = 0; i < n; i++) {
            System.out.println("\nStudent " + (i + 1) + ":");
            students[i].displayResult();
        }

        if (presentCount > 0) {
            double average = (double) totalPresentMarks / presentCount;
            System.out.printf("%nClass Average (Present Students): %.2f%n", average);
        }

        sc.close();
    }
}
