package users;

public class Teacher extends User {
    public Teacher(String id, String name, String email, String password) {
        super(id, name, email, password);
    }
    
    @Override
    public String getType() {
        return "Teacher";
    }
    
    @Override
    public String getCSVLine() {
        return String.join(",",
            getType(),
            escape(id),
            escape(name),
            escape(email),
            escape(password)
        );
    }
}