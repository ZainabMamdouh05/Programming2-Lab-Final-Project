package exceptions;

public class AuthException extends Exception {
	// for login errors
    private static final long serialVersionUID = 1L;
    
    @Override
    public String getMessage() {
        return "Invalid email or password";
    }
}