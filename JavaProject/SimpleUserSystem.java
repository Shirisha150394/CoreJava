package JavaProject;

class Admin extends User {
    
    public Admin(String name, String email, String userId) {
        super(name, email, userId);
    }

    
    public void viewProfile() {
        System.out.println("Admin: " + getName() + ", Email: " + getEmail());
    }

    public void removeUser(User user) {
        System.out.println(user.getName() + "User  has been removed from the system.");
    }
}