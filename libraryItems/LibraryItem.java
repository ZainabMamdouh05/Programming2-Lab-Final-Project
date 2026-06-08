package libraryItems;



public abstract class LibraryItem {
	// The parent class that contains the mutual info of any item in the library can be borrowed 
	   
    protected String id;
    protected String title;
    protected String author;
    protected int year;
    protected String category;
    
    public LibraryItem(String id, String title, String author, int year, String category) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.year = year;
        this.category = category;
    }
    
    public String escape(String s) {
        return s.replaceAll(",", "،");
    }
    
    public abstract String getType();
    public abstract String getCSVLine();
    
    // Getters
    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public int getYear() { return year; }
    public String getCategory() { return category; }
    
    // Setters
    public void setTitle(String title) { this.title = title; }
    public void setAuthor(String author) { this.author = author; }
    public void setYear(int year) { this.year = year; }
    public void setCategory(String category) { this.category = category; }
}


