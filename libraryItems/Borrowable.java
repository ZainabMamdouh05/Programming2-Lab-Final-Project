package libraryItems;

import exceptions.*;

public interface Borrowable {
	/* Interface for the items that can be borrowed like Books and Magazines ,
	 *  contains the methods that should be redefined for different subclasses
     */
	
	void borrow(String userId) throws AlreadyBorrowedException;
    void returnItem(String userId);
    boolean isBorrowed();
}
