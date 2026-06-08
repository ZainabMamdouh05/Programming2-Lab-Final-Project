package managers;


import java.util.*;
import java.io.*;
import users.*;
import exceptions.*;

public class UserManager {
    private ArrayList<User> users = new ArrayList<>();
    private File file = new File("users.csv");
    
    public void registerUser(User user) throws ValidationException {
        if (user.getName().isEmpty() || user.getEmail().isEmpty() || user.getPassword().isEmpty()) {
            throw new ValidationException("All fields are required");
        }
        
        for (User u : users) {
            if (u.getEmail().equals(user.getEmail())) {
                throw new ValidationException("Email already exists");
            }
        }
        
        users.add(user);
        saveToFile();
    }
    
    public User login(String email, String password) throws AuthException {
        for (User user : users) {
            if (user.getEmail().equals(email) && user.getPassword().equals(password)) {
                return user;
            }
        }
        throw new AuthException();
    }
    
    public void updateUser(String id, String name, String email, String password) throws ValidationException {
        User user = getUserById(id);
        if (user == null) {
            throw new ValidationException("User not found");
        }
        
        if (!name.isEmpty()) user.setName(name);
        if (!email.isEmpty()) user.setEmail(email);
        if (!password.isEmpty()) user.setPassword(password);
        
        saveToFile();
    }
    
    public void loadFromFile() {
        if (!file.exists()) return;
        
        try {
            Scanner sc = new Scanner(file);
            while (sc.hasNextLine()) {
                String line = sc.nextLine().trim();
                if (line.isEmpty()) continue;
                
                String[] parts = line.split(",");
                if (parts.length >= 5) {
                    String type = parts[0];
                    String id = parts[1];
                    String name = parts[2];
                    String email = parts[3];
                    String password = parts[4];
                    
                    User user;
                    if (type.equals("Student")) {
                        user = new Student(id, name, email, password);
                    } else {
                        user = new Teacher(id, name, email, password);
                    }
                    users.add(user);
                }
            }
            sc.close();
        } catch (IOException ex) {
            System.out.println("Error loading users: " + ex.getMessage());
        }
    }
    
    private void saveToFile() {
        try {
            FileWriter fr = new FileWriter(file);
            for (User user : users) {
                fr.write(user.getCSVLine() + "\n");
            }
            fr.close();
        } catch (IOException ex) {
            System.out.println("Error saving users: " + ex.getMessage());
        }
    }
    
    public User getUserById(String id) {
        for (User user : users) {
            if (user.getId().equals(id)) {
                return user;
            }
        }
        return null;
    }
}