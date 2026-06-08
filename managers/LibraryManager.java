package managers;


import java.util.*;
import java.io.*;
import libraryItems.*;
import exceptions.*;


public class LibraryManager {
	//handles adding,searching,listing,updating items. 
    
    private ArrayList<LibraryItem> items = new ArrayList<>();
    private File file = new File("items.csv");
    private File transactionFile = new File("transactions.txt");
    
    // Add new item
    public void addItem(LibraryItem item) {
        items.add(item);
        saveToFile();
        System.out.println("Item added successfully! ID: " + item.getId());
    }
    
    // Update item data
    
    public void updateItem(String id, String title, String author, Integer year, String category) throws ItemNotFoundException {
        LibraryItem item = getItemById(id);
        if (item == null) {
            throw new ItemNotFoundException();
        }
        
        if (title != null && !title.isEmpty()) item.setTitle(title);
        if (author != null && !author.isEmpty()) item.setAuthor(author);
        if (year != null && year > 0) item.setYear(year);
        if (category != null && !category.isEmpty()) item.setCategory(category);
        
        saveToFile();
        System.out.println("Item updated successfully!");
    }
    
    // List all itmes 
    public ArrayList<LibraryItem> getAllItems(String sortBy) {
        ArrayList<LibraryItem> sortedItems = new ArrayList<>(items);
        
        if ("title".equalsIgnoreCase(sortBy)) {
            Collections.sort(sortedItems, new Comparator<LibraryItem>() {
                @Override
                public int compare(LibraryItem o1, LibraryItem o2) {
                    return o1.getTitle().compareToIgnoreCase(o2.getTitle());
                }
            });
        } else if ("year".equalsIgnoreCase(sortBy)) {
            Collections.sort(sortedItems, new Comparator<LibraryItem>() {
                @Override
                public int compare(LibraryItem o1, LibraryItem o2) {
                    return Integer.compare(o1.getYear(), o2.getYear());
                }
            });
        }
        
        return sortedItems;
    }
    
    // Search by title
    public ArrayList<LibraryItem> searchByTitle(String title) {
        ArrayList<LibraryItem> result = new ArrayList<>();
        for (LibraryItem item : items) {
            if (item.getTitle().toLowerCase().contains(title.toLowerCase())) {
                result.add(item);
            }
        }
        return result;
    }
    
    // Search by author (taking in consideration author can have many books)
    public ArrayList<LibraryItem> searchByAuthor(String author) {
        ArrayList<LibraryItem> result = new ArrayList<>();
        for (LibraryItem item : items) {
            if (item.getAuthor().toLowerCase().contains(author.toLowerCase())) {
                result.add(item);
            }
        }
        return result;
    }
    
    public void borrowItem(String itemId, String userId) throws ItemNotFoundException, AlreadyBorrowedException {
        LibraryItem item = getItemById(itemId);
        if (item == null) {
            throw new ItemNotFoundException();
        }
        
        if (item instanceof Borrowable) {
            ((Borrowable) item).borrow(userId);
            logTransaction("BORROW", itemId, userId);
            saveToFile();
        }
    }
    
    public void returnItem(String itemId, String userId) throws ItemNotFoundException {
        LibraryItem item = getItemById(itemId);
        if (item == null) {
            throw new ItemNotFoundException();
        }
        
        if (item instanceof Borrowable) {
            ((Borrowable) item).returnItem(userId);
            logTransaction("RETURN", itemId, userId);
            saveToFile();
        }
    }
    
    private void logTransaction(String type, String itemId, String userId) {
        try {
            FileWriter fr = new FileWriter(transactionFile, true);
            fr.write(type + " - Item: " + itemId + " - User: " + userId + " - Time: " + new Date() + "\n");
            fr.close();
        } catch (IOException ex) {
            System.out.println("Error logging transaction: " + ex.getMessage());
        }
    }
    
    public void loadFromFile() throws AlreadyBorrowedException {
        if (!file.exists()) return;
        
        try {
            Scanner sc = new Scanner(file);
            while (sc.hasNextLine()) {
                String line = sc.nextLine().trim();
                if (line.isEmpty()) continue;
                
                String[] parts = line.split(",");
                if (parts.length >= 6) {
                    String type = parts[0];
                    String id = parts[1];
                    String title = parts[2];
                    String author = parts[3];
                    int year = Integer.parseInt(parts[4]);
                    String category = parts[5];
                    
                    LibraryItem item;
                    if (type.equals("Book")) {
                        boolean borrowed = Boolean.parseBoolean(parts[6]);
                        String borrowedBy = parts.length > 7 ? parts[7] : "";
                        item = new Book(id, title, author, year, category);
                        if (borrowed) {
                            ((Book) item).borrow(borrowedBy);
                        }
                    } else {
                        int issueNumber = Integer.parseInt(parts[6]);
                        boolean borrowed = Boolean.parseBoolean(parts[7]);
                        String borrowedBy = parts.length > 8 ? parts[8] : "";
                        item = new Magazine(id, title, author, year, category, issueNumber);
                        if (borrowed) {
                            ((Magazine) item).borrow(borrowedBy);
                        }
                    }
                    items.add(item);
                }
            }
            sc.close();
        } catch (IOException ex) {
            System.out.println("Error loading items: " + ex.getMessage());
        }
    }
    
    private void saveToFile() {
        try {
            FileWriter fr = new FileWriter(file);
            for (LibraryItem item : items) {
                fr.write(item.getCSVLine() + "\n");
            }
            fr.close();
        } catch (IOException ex) {
            System.out.println("Error saving items: " + ex.getMessage());
        }
    }
    
    // Statistics methods
    public int getTotalItems() {
        return items.size();
    }
    
    public int getBorrowedItemsCount() {
        int count = 0;
        for (LibraryItem item : items) {
            if (item instanceof Borrowable && ((Borrowable) item).isBorrowed()) {
                count++;
            }
        }
        return count;
    }
    
    public HashSet<String> getDistinctCategories() {
        HashSet<String> categories = new HashSet<>();
        for (LibraryItem item : items) {
            categories.add(item.getCategory());
        }
        return categories;
    }
    
    public LibraryItem getItemById(String id) {
        for (LibraryItem item : items) {
            if (item.getId().equals(id)) {
                return item;
            }
        }
        return null;
    }
}