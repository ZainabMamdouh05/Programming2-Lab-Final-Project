package libraryItems; 

import exceptions.*;

public class Magazine extends LibraryItem implements Borrowable {
    private boolean borrowed;
    private String borrowedBy;
    private int issueNumber;// something new to differentiate between the magazine and the book :))
    
    
    public Magazine(String id, String title, String author, int year, String category, int issueNumber) {
        super(id, title, author, year, category);
        this.issueNumber = issueNumber;
        this.borrowed = false;
        this.borrowedBy = "";
    }
    
    @Override
    public String getType() {
        return "Magazine";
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
            String.valueOf(issueNumber),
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
    
    public int getIssueNumber() {
        return issueNumber;
    }
    
    public String getBorrowedBy() {
        return borrowedBy;
    }
}