package library; 
// StdName : Zainab Abu Hassira ,StdID : 220230659

import java.util.*;
import java.util.UUID;// To have "Universally Unique Identifier", to generate random, unique IDs
import exceptions.*;
import managers.*;
import users.*;
import libraryItems.*;

public class LibraryApp {
    private static UserManager userManager = new UserManager();
    private static LibraryManager libraryManager = new LibraryManager();
    private static Scanner scanner = new Scanner(System.in);
    private static User currentUser = null;
    
    static {
        System.out.println("=== Library Management System ===");
        userManager.loadFromFile();
        try {
			libraryManager.loadFromFile();
		} catch (AlreadyBorrowedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    }
    
    public static void main(String[] args) {
        while (true) {
            if (currentUser == null) {
                showMainMenu();
            } else {
                showUserMenu();
            }
        }
    }
    
    private static void showMainMenu() {
        System.out.println("\n=== Main Menu ===");
        System.out.println("1. Register");
        System.out.println("2. Login");
        System.out.println("3. Exit");
        System.out.print("Choose option: ");
        
        int choice = getIntInput();
        
        switch (choice) {
            case 1:
                register();
                break;
            case 2:
                login();
                break;
            case 3:
                System.out.println("Goodbye!");
                System.exit(0);
                break;
            default:
                System.out.println("Invalid option!");
        }
    }
    
    private static void showUserMenu() {
        System.out.println("\n=== Welcome " + currentUser.getName() + " ===");
        System.out.println("1. Browse Items");
        System.out.println("2. Search Items");
        System.out.println("3. Borrow Item");
        System.out.println("4. Return Item");
        System.out.println("5. Add New Item");
        System.out.println("6. Update Item Data");
        System.out.println("7. View Profile");
        System.out.println("8. Edit Profile");
        System.out.println("9. Show Statistics");
        System.out.println("10. Logout");
        System.out.print("Choose option: ");
        
        int choice = getIntInput();
        
        switch (choice) {
            case 1:
                browseItems();
                break;
            case 2:
                searchItems();
                break;
            case 3:
                borrowItem();
                break;
            case 4:
                returnItem();
                break;
            case 5:
                addNewItem();
                break;
            case 6:
                updateItemData();
                break;
            case 7:
                viewProfile();
                break;
            case 8:
                editProfile();
                break;
            case 9:
                showStatistics();
                break;
            case 10:
                currentUser = null;
                System.out.println("Logged out successfully!");
                break;
            default:
                System.out.println("Invalid option!");
        }
    }
    
    private static void register() {
        System.out.println("\n=== Register ===");
        System.out.print("Enter name: ");
        String name = scanner.nextLine();
        
        System.out.print("Enter email: ");
        String email = scanner.nextLine();
        
        System.out.print("Enter password: ");
        String password = scanner.nextLine();
        
        System.out.print("Are you a Student (1) or Teacher (2): ");
        int type = getIntInput();
        
        String id = UUID.randomUUID().toString();
        User user;
        
        if (type == 1) {
            user = new Student(id, name, email, password);
        } else {
            user = new Teacher(id, name, email, password);
        }
        
        try {
            userManager.registerUser(user);
            System.out.println("Registration successful!");
        } catch (ValidationException ex) {
            System.out.println("Error: " + ex.getMessage());
        }
    }
    
    private static void login() {
        System.out.println("\n=== Login ===");
        System.out.print("Enter email: ");
        String email = scanner.nextLine();
        
        System.out.print("Enter password: ");
        String password = scanner.nextLine();
        
        try {
            currentUser = userManager.login(email, password);
            System.out.println("Login successful! Welcome " + currentUser.getName());
        } catch (AuthException ex) {
            System.out.println("Error: " + ex.getMessage());
        }
    }
    
    private static void browseItems() {
        System.out.println("\n=== Browse Items ===");
        System.out.println("Sort by: 1. Title  2. Year  3. No sorting");
        System.out.print("Choose option: ");
        int sortChoice = getIntInput();
        
        String sortBy = "";
        if (sortChoice == 1) sortBy = "title";
        else if (sortChoice == 2) sortBy = "year";
        
        ArrayList<LibraryItem> items = libraryManager.getAllItems(sortBy);
        
        if (items.isEmpty()) {
            System.out.println("No items available.");
            return;
        }
        
        System.out.println("\n=== Library Items (" + items.size() + " items) ===");
        for (LibraryItem item : items) {
            String status = "Available";
            if (item instanceof Borrowable && ((Borrowable) item).isBorrowed()) {
                status = "Borrowed";
            }
            System.out.println("ID: " + item.getId() + " | " + item.getType() + " | " + 
                             item.getTitle() + " by " + item.getAuthor() + " (" + 
                             item.getYear() + ") | " + item.getCategory() + " | " + status);
        }
    }
    
    private static void searchItems() {
        System.out.println("\n=== Search Items ===");
        System.out.println("1. Search by Title");
        System.out.println("2. Search by Author");
        System.out.print("Choose option: ");
        
        int choice = getIntInput();
        
        System.out.print("Enter search term: ");
        String term = scanner.nextLine();
        
        ArrayList<LibraryItem> results;
        if (choice == 1) {
            results = libraryManager.searchByTitle(term);
        } else {
            results = libraryManager.searchByAuthor(term);
        }
        
        if (results.isEmpty()) {
            System.out.println("No items found.");
        } else {
            System.out.println("\n=== Search Results (" + results.size() + " items) ===");
            for (LibraryItem item : results) {
                String status = "Available";
                if (item instanceof Borrowable && ((Borrowable) item).isBorrowed()) {
                    status = "Borrowed";
                }
                System.out.println("ID: " + item.getId() + " | " + item.getType() + " | " + 
                                 item.getTitle() + " by " + item.getAuthor() + " (" + 
                                 item.getYear() + ") | " + status);
            }
        }
    }
    
    // NEW METHOD: ADD NEW ITEM
    private static void addNewItem() {
        System.out.println("\n=== Add New Item ===");
        System.out.println("1. Add Book");
        System.out.println("2. Add Magazine");
        System.out.print("Choose option: ");
        
        int choice = getIntInput();
        
        System.out.print("Enter title: ");
        String title = scanner.nextLine();
        
        System.out.print("Enter author: ");
        String author = scanner.nextLine();
        
        System.out.print("Enter year: ");
        int year = getIntInput();
        
        System.out.print("Enter category: ");
        String category = scanner.nextLine();
        
        String id = "ITEM_" + UUID.randomUUID().toString().substring(0, 8);
        
        LibraryItem item;
        if (choice == 1) {
            item = new Book(id, title, author, year, category);
        } else {
            System.out.print("Enter issue number: ");
            int issueNumber = getIntInput();
            item = new Magazine(id, title, author, year, category, issueNumber);
        }
        
        libraryManager.addItem(item);
    }
    
    // NEW METHOD: UPDATE ITEM DATA
    private static void updateItemData() {
        System.out.println("\n=== Update Item Data ===");
        System.out.print("Enter item ID to update: ");
        String itemId = scanner.nextLine();
        
        try {
            LibraryItem existingItem = libraryManager.getItemById(itemId);
            if (existingItem == null) {
                throw new ItemNotFoundException();
            }
            
            System.out.println("Current item: " + existingItem.getTitle() + " by " + existingItem.getAuthor());
            System.out.println("Leave field empty to keep current value");
            
            System.out.print("Enter new title: ");
            String title = scanner.nextLine();
            
            System.out.print("Enter new author: ");
            String author = scanner.nextLine();
            
            System.out.print("Enter new year (0 to keep current): ");
            int yearInput = getIntInput();
            Integer year = yearInput > 0 ? yearInput : null;
            
            System.out.print("Enter new category: ");
            String category = scanner.nextLine();
            
            libraryManager.updateItem(itemId, title, author, year, category);
            
        } catch (ItemNotFoundException ex) {
            System.out.println("Error: " + ex.getMessage());
        }
    }
    
    private static void borrowItem() {
        System.out.println("\n=== Borrow Item ===");
        System.out.print("Enter item ID: ");
        String itemId = scanner.nextLine();
        
        try {
            libraryManager.borrowItem(itemId, currentUser.getId());
            System.out.println("Item borrowed successfully!");
        } catch (ItemNotFoundException | AlreadyBorrowedException ex) {
            System.out.println("Error: " + ex.getMessage());
        }
    }
    
    private static void returnItem() {
        System.out.println("\n=== Return Item ===");
        System.out.print("Enter item ID: ");
        String itemId = scanner.nextLine();
        
        try {
            libraryManager.returnItem(itemId, currentUser.getId());
            System.out.println("Item returned successfully!");
        } catch (ItemNotFoundException ex) {
            System.out.println("Error: " + ex.getMessage());
        }
    }
    
    private static void viewProfile() {
        System.out.println("\n=== Your Profile ===");
        System.out.println("ID: " + currentUser.getId());
        System.out.println("Name: " + currentUser.getName());
        System.out.println("Email: " + currentUser.getEmail());
        System.out.println("Type: " + currentUser.getType());
    }
    
    private static void editProfile() {
        System.out.println("\n=== Edit Profile ===");
        System.out.print("Enter new name (leave empty to keep current): ");
        String name = scanner.nextLine();
        
        System.out.print("Enter new email (leave empty to keep current): ");
        String email = scanner.nextLine();
        
        System.out.print("Enter new password (leave empty to keep current): ");
        String password = scanner.nextLine();
        
        try {
            userManager.updateUser(currentUser.getId(), name, email, password);
            System.out.println("Profile updated successfully!");
            
            // Reload current user
            currentUser = userManager.getUserById(currentUser.getId());
        } catch (ValidationException ex) {
            System.out.println("Error: " + ex.getMessage());
        }
    }
    
    private static void showStatistics() {
        System.out.println("\n=== Library Statistics ===");
        System.out.println("Total Items: " + libraryManager.getTotalItems());
        System.out.println("Borrowed Items: " + libraryManager.getBorrowedItemsCount());
        System.out.println("Available Items: " + (libraryManager.getTotalItems() - libraryManager.getBorrowedItemsCount()));
        
        HashSet<String> categories = libraryManager.getDistinctCategories();
        System.out.println("Categories: " + String.join(", ", categories));
    }
    
    private static int getIntInput() {
        while (true) {
            try {
                int input = scanner.nextInt();
                scanner.nextLine(); // consume newline
                return input;
            } catch (InputMismatchException e) {
                System.out.print("Please enter a valid number: ");
                scanner.nextLine(); // clear invalid input
            }
        }
    }
}