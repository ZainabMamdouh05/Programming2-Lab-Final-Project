package users;


public abstract class User {
	/* The parent class , here where we write the mutual
	 *attributes between the users , to avoid duplicated codes "rewrite it in every user class"
	*/
    protected String id;
    protected String name;
    protected String email;
    protected String password;
    
    public User(String id, String name, String email, String password) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.password = password;
    }
    
    public String escape(String s) {
        return s.replaceAll(",", "،");
    }
    
    public abstract String getType();
    public abstract String getCSVLine();
    
    // Getters
    public String getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPassword() { return password; }
    
    // Setters
    public void setName(String name) { this.name = name; }
    public void setEmail(String email) { this.email = email; }
    public void setPassword(String password) { this.password = password; }
}


