import models.*;
import services.UserService;
import java.util.Scanner;

public class Main {
    private static Scanner sc = new Scanner(System.in);
    private static UserService userService = new UserService();

    public static void main(String[] args) {
        boolean exit = false;
        while (!exit) {
            System.out.println("\n=== Centralized Scholarship System ===");
            System.out.println("1. Login");
            System.out.println("2. Register Student");
            System.out.println("3. Register Institution");
            System.out.println("4. Create Admin (only once)");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            String choice = sc.nextLine();

            switch (choice) {
                case "1":
                    login();
                    break;
                case "2":
                    registerStudent();
                    break;
                case "3":
                    registerInstitution();
                    break;
                case "4":
                    createAdmin();
                    break;
                case "5":
                    exit = true;
                    System.out.println("Exiting system...");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }

    private static void login() {
        System.out.print("Enter Email: ");
        String email = sc.nextLine();
        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        User user = userService.login(email, password);
        if (user == null) {
            System.out.println("Invalid email or password.");
            return;
        }

        switch (user.getRole()) {
            case STUDENT:
                studentMenu((Student) user);
                break;
            case INSTITUTION:
                institutionMenu((Institution) user);
                break;
            case ADMIN:
                adminMenu((Admin) user);
                break;
        }
    }

    private static void registerStudent() {
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Email: ");
        String email = sc.nextLine();
        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        userService.registerStudent(name, email, password);
    }

    private static void registerInstitution() {
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Email: ");
        String email = sc.nextLine();
        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        userService.registerInstitution(name, email, password);
    }

    private static void createAdmin() {
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Email: ");
        String email = sc.nextLine();
        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        userService.addAdmin(name, email, password);
    }


    private static void studentMenu(Student student) {
        boolean logout = false;
        while (!logout) {
            System.out.println("\n=== Student Menu (" + student.getName() + ") ===");
            System.out.println("1. Browse Scholarships");
            System.out.println("2. Search Scholarships");
            System.out.println("3. Apply for Scholarship");
            System.out.println("4. Logout");
            System.out.print("Enter choice: ");

            String choice = sc.nextLine();
            switch (choice) {
                case "1":
                    System.out.println("[Student] Browsing scholarships (to be implemented)...");
                    break;
                case "2":
                    System.out.println("[Student] Searching scholarships (to be implemented)...");
                    break;
                case "3":
                    System.out.println("[Student] Applying for scholarship (to be implemented)...");
                    break;
                case "4":
                    logout = true;
                    System.out.println("Logging out...");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }


    private static void institutionMenu(Institution inst) {
        boolean logout = false;
        while (!logout) {
            System.out.println("\n=== Institution Menu (" + inst.getName() + ") ===");
            System.out.println("1. Post Scholarship");
            System.out.println("2. Approve/Decline Applications");
            System.out.println("3. Logout");
            System.out.print("Enter choice: ");

            String choice = sc.nextLine();
            switch (choice) {
                case "1":
                    System.out.println("[Institution] Posting scholarship (to be implemented)...");
                    break;
                case "2":
                    System.out.println("[Institution] Approving/Declining applications (to be implemented)...");
                    break;
                case "3":
                    logout = true;
                    System.out.println("Logging out...");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }


    private static void adminMenu(Admin admin) {
        boolean logout = false;
        while (!logout) {
            System.out.println("\n=== Admin Menu (" + admin.getName() + ") ===");
            System.out.println("1. View All Users");
            System.out.println("2. View All Scholarships");
            System.out.println("3. Logout");
            System.out.print("Enter choice: ");

            String choice = sc.nextLine();
            switch (choice) {
                case "1":
                    userService.getAllUsers().forEach(u ->
                            System.out.println(u.getId() + " | " + u.getName() + " | " + u.getRole()));
                    break;
                case "2":
                    System.out.println("[Admin] Viewing all scholarships (to be implemented)...");
                    break;
                case "3":
                    logout = true;
                    System.out.println("Logging out...");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}
