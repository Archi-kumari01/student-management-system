import java.util.Scanner;

 class Student{
    String name;
    int roll ;

    Student(String name, int roll ) {
        this.name = name;
        this.roll = roll ;
    }
}
 public class StudentManagementSystem {
   static Student[] students = new Student[100];
   static int count = 0;
   static Scanner sc=new Scanner(System.in);
      public static void main(String[] args) {

        while (true) {
            System.out.println("\n---Student Management System---");
            System.out.println("1. Add Student");
            System.out.println("2. View Student");
            System.out.println("3. Search Student by roll");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Choose: ");

            int choice = sc.nextInt();

            if (choice == 1) {
                addStudent();
            } else if (choice == 2) {
                viewStudents();
            } else if (choice == 3) {
                searchStudent();
            } else if (choice == 4) {
                deleteStudent();
            } else if (choice == 5) {
                System.out.println("Bye!");
                break;
            } else {
                System.out.println("Invalid choice");
            }
        }
    }
    static void addStudent() {
        if (count == students.length) {
            System.out.println("Limit reached!");
            return;
        }

        System.out.print("Enter name: ");
        String name = sc.next();

        System.out.print("Enter roll number: ");
        int roll = sc.nextInt();

        students[count] = new Student(name, roll);
        count++;

        System.out.println("Student added successfully!");
    }

    static void viewStudents() {
        if (count == 0) {
            System.out.println("No students yet");
            return;
        }

        for (int i = 0; i < count; i++) {
            System.out.println( students[i].roll + " - " + students[i].name );
        }
    }

    static void searchStudent() {

        System.out.print("Enter roll number to search: ");
        int roll = sc.nextInt();

        for (int i = 0; i < count; i++) {
            if (students[i].roll == roll) {
                System.out.print("Found: " + students[i].name  );
                return;
            }
        }

        System.out.println("Student not found.");
    }

    static void deleteStudent() {

        System.out.print("Enter roll number to delete: ");
        int roll = sc.nextInt();

        for (int i = 0; i < count; i++) {

            if (students[i].roll == roll) {

                for (int j = i; j < count - 1; j++) {
                    students[j] = students[j + 1];
                }

                count--;
                System.out.println("Student deleted.");
                return;
            }
        }

        System.out.println("Student not found.");
    }
}