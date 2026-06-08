package exceptions;


public class ItemNotFoundException extends Exception {
	//when searching for a non-existent item
    
    @Override
    public String getMessage() {
        return "Item not found";
    }
}