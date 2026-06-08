package exceptions;


public class ValidationException extends Exception {
	// for invalid inputs (e.g., duplicate email, empty fields). 
    
    public ValidationException(String message) {
        super(message);
    }
}