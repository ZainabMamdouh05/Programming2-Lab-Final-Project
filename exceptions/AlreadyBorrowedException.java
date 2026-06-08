package exceptions;


public class AlreadyBorrowedException extends Exception {
	//when trying to borrow an already borrowed item. 
    private static final long serialVersionUID = 1L;
    
    @Override
    public String getMessage() {
        return "Item is already borrowed";
    }
}