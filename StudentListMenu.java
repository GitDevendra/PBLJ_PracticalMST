import java.util.*;

class EmptyListException extends Exception {
    public EmptyListException(String message) {
        super(message);
    }
}

public class StudentListMenu {
    private List<String> students;

    public StudentListMenu() {
        students = new ArrayList<>();
    }

    public void addStudent(String name) {
        students.add(name);
        System.out.println(name + " has been added.");
    }

    public void removeStudent(String name) throws EmptyListException {
        if (students.isEmpty()) {
            throw new EmptyListException("The student list is empty. Cannot remove any student.");
        }
        if (students.remove(name)) {
            System.out.println(name + " has been removed.");
        } else {
            System.out.println(name + " is not in the list.");
        }
    }

    public void displayStudents() throws EmptyListException {
        if (students.isEmpty()) {
            throw new EmptyListException("The student list is empty.");
        }
        System.out.println("Student List:");
        for (String student : students) {
            System.out.println(student);
        }
    }

    public static void main(String[] args) {
        StudentListMenu menu = new StudentListMenu();
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("\nMenu:");
            System.out.println("1. Add Student");
            System.out.println("2. Remove Student");
            System.out.println("3. Display Students");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline
            try {
                switch (choice) {
                    case 1:
                        System.out.print("Enter student name to add: ");
                        String nameToAdd = scanner.nextLine();
                        menu.addStudent(nameToAdd);
                        break;
                    case 2:
                        System.out.print("Enter student name to remove: ");
                        String nameToRemove = scanner.nextLine();
                        menu.removeStudent(nameToRemove);
                        break;
                    case 3:
                        menu.displayStudents();
                        break;
                    case 4:
                        System.out.println("Exiting program.");
                        scanner.close();
                        return;
                    default:
                        System.out.println("Invalid choice. Please try again.");
                }
            } catch (EmptyListException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
