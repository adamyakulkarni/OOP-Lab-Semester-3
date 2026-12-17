import java.util.Scanner;

class Student {
    private String usn;
    private String name;

    public Student() {
        this.usn = "";
        this.name = "";
    }

    public Student(String usn, String name) {
        this.usn = usn;
        this.name = name;
    }

    public void accept(Scanner sc) {
        System.out.print("Enter USN: ");
        this.usn = sc.nextLine();

        System.out.print("Enter Name: ");
        this.name = sc.nextLine();
    }

    public void display() {
        System.out.println("USN  : " + this.usn);
        System.out.println("Name : " + this.name);
    }
}

public class StudentDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int count = sc.nextInt();
        sc.nextLine();

        Student[] students = new Student[count];

        for (int i = 0; i < count; i++) {
            System.out.println("\nEnter details of Student " + (i + 1) + ":");
            students[i] = new Student();
            students[i].accept(sc);
        }

        System.out.println("\nStudent Details:");
        for (int i = 0; i < count; i++) {
            System.out.println("\nStudent " + (i + 1) + ":");
            students[i].display();
        }

        sc.close();
    }
}
