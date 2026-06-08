package users;

public class Student extends User {
    public Student(String id, String name, String email, String password) {
        super(id, name, email, password);
    }
    
    @Override
    public String getType() {
        return "Student";
    }
    
    @Override
    public String getCSVLine() { 
    	
        return String.join(",", // دالة عشان تربط المعلومات المدخلة وتحطهم في الملف النصي شبيهة بال toString
        	       
            getType(),
            escape(id),
            escape(name),
            escape(email),
            escape(password)
        );
    }
}
