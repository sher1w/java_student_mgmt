import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        StudentManager manager = new StudentManager();
        Scanner sc = new Scanner(System.in);

        System.out.println("=========================================");
        System.out.println("     STUDENT MANAGEMENT SYSTEM          ");
        System.out.println("=========================================");

        while (true) {
            System.out.println("\n----- MENU -----");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student by ID");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice;
            try {
                choice = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number between 1-5.");
                continue;
            }

            switch (choice) {

                case 1: // Add Student
                    try {
                        System.out.print("Enter Student ID: ");
                        int id = Integer.parseInt(sc.nextLine().trim());

                        System.out.print("Enter Student Name: ");
                        String name = sc.nextLine().trim();
                        if (name.isEmpty()) {
                            System.out.println("Name cannot be empty.");
                            break;
                        }

                        System.out.print("Enter CGPA (0.0 - 10.0): ");
                        double cgpa = Double.parseDouble(sc.nextLine().trim());
                        if (cgpa < 0.0 || cgpa > 10.0) {
                            System.out.println("CGPA must be between 0.0 and 10.0.");
                            break;
                        }

                        manager.addStudent(new Student(id, name, cgpa));
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid input. Please enter correct values.");
                    }
                    break;

                case 2: // View All Students
                    manager.viewAll();
                    break;

                case 3: // Search by ID
                    try {
                        System.out.print("Enter Student ID to search: ");
                        int id = Integer.parseInt(sc.nextLine().trim());
                        Student found = manager.searchById(id);
                        if (found != null) {
                            System.out.println("\nStudent Found:");
                            found.display();
                        } else {
                            System.out.println("Student with ID " + id + " not found.");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid ID. Please enter a number.");
                    }
                    break;

                case 4: // Delete by ID
                    try {
                        System.out.print("Enter Student ID to delete: ");
                        int id = Integer.parseInt(sc.nextLine().trim());
                        manager.deleteById(id);
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid ID. Please enter a number.");
                    }
                    break;

                case 5: // Exit
                    System.out.println("Thank you for using Student Management System. Goodbye!");
                    sc.close();
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid choice. Please enter a number between 1-5.");
            }
        }
    }
}
