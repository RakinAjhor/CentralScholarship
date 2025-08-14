package services;

import models.*;
import utils.FileHandler;
import java.util.*;

public class UserService {
    private static final String USER_FILE = "data/users.txt";
    private List<User> users;

    public UserService() {
        this.users = new ArrayList<>();
        loadUsers();
    }

    // Load all users from file
    private void loadUsers() {
        List<String> lines = FileHandler.readFile(USER_FILE);

        for (String line : lines) {
            String[] parts = line.split(",");
            if (parts.length != 5) continue;

            String id = parts[0];
            String name = parts[1];
            String email = parts[2];
            String password = parts[3];
            Role role = Role.valueOf(parts[4]);

            switch (role) {
                case STUDENT:
                    users.add(new Student(id, name, email, password));
                    break;
                case INSTITUTION:
                    users.add(new Institution(id, name, email, password));
                    break;
                case ADMIN:
                    users.add(new Admin(id, name, email, password));
                    break;
            }
        }
    }

    // Save all users to file
    private void saveUsers() {
        List<String> data = new ArrayList<>();
        for (User user : users) {
            data.add(user.toCSV());
        }
        FileHandler.writeFile(USER_FILE, data);
    }

    // Generate new ID
    private String generateId(Role role) {
        int count = 1;
        String prefix = (role == Role.STUDENT) ? "S" : (role == Role.INSTITUTION) ? "I" : "A";

        while (true) {
            String id = prefix + String.format("%03d", count);
            boolean exists = users.stream().anyMatch(u -> u.getId().equals(id));
            if (!exists) return id;
            count++;
        }
    }

    // Register new student
    public void registerStudent(String name, String email, String password) {
        String id = generateId(Role.STUDENT);
        users.add(new Student(id, name, email, password));
        saveUsers();
        System.out.println("Student registered successfully with ID: " + id);
    }

    // Register new institution
    public void registerInstitution(String name, String email, String password) {
        String id = generateId(Role.INSTITUTION);
        users.add(new Institution(id, name, email, password));
        saveUsers();
        System.out.println("Institution registered successfully with ID: " + id);
    }

    // Add admin (only one allowed)
    public void addAdmin(String name, String email, String password) {
        boolean adminExists = users.stream().anyMatch(u -> u.getRole() == Role.ADMIN);
        if (adminExists) {
            System.out.println("Admin already exists. Cannot create another.");
            return;
        }
        String id = generateId(Role.ADMIN);
        users.add(new Admin(id, name, email, password));
        saveUsers();
        System.out.println("Admin created successfully with ID: " + id);
    }

    // Login method
    public User login(String email, String password) {
        for (User user : users) {
            if (user.getEmail().equalsIgnoreCase(email) && user.getPassword().equals(password)) {
                return user;
            }
        }
        return null;
    }

    // Get all users (for admin view)
    public List<User> getAllUsers() {
        return users;
    }
}
