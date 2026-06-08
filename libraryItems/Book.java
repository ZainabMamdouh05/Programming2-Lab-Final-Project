package libraryItems;

import exceptions.*;

public class Book extends LibraryItem implements Borrowable {
    private boolean borrowed;
    private String borrowedBy;
    
    public Book(String id, String title, String author, int year, String category) {
        super(id, title, author, year, category);
        this.borrowed = false;
        this.borrowedBy = "";
    }
    
    @Override
    public String getType() {
        return "Book";
    }
    
    @Override
    public String getCSVLine() {
        return String.join(",",
            getType(),
            escape(id),
            escape(title),
            escape(author),
            String.valueOf(year),
            escape(category),
            String.valueOf(borrowed),
            escape(borrowedBy)
        );
    }
    
    @Override
    public void borrow(String userId) throws AlreadyBorrowedException {
        if (borrowed) {
            throw new AlreadyBorrowedException();
        }
        borrowed = true;
        borrowedBy = userId;
    }
    
    @Override
    public void returnItem(String userId) {
        if (borrowedBy.equals(userId)) {
            borrowed = false;
            borrowedBy = "";
        }
    }
    
    @Override
    public boolean isBorrowed() {
        return borrowed;
    }
    
    public String getBorrowedBy() {
        return borrowedBy;
    }
}
