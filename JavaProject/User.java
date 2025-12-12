package JavaProject;
abstract class User {
    private String name;
    private String email;
    private String userId;

    public User(String name, String email, String userId) {
        this.name = name;
        this.email = email;
        this.userId = userId;
    }

    
    public abstract void viewProfile();

    public final void displayWelcome() {
        System.out.println("Welcome to EduSmart LMS");
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getUserId() {
        return userId;
    }




public static void main(String[] args) {

	System.out.println("Abstract class ");
}

public void trackProgress() {

	
}
}
