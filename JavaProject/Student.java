package JavaProject;
class Student extends User implements ProgressTrackable {
    private String enrolledCourse1;
    private String enrolledCourse2;

 
    public Student(String name, String email, String userId) {
        super(name, email, userId);
        this.enrolledCourse1 = null;
        this.enrolledCourse2 = null;
    }

   
    public void viewProfile() {
        System.out.println("Student: " + getName() + ", Email: " + getEmail());
        System.out.println("Enrolled Courses: " + (enrolledCourse1 != null ? enrolledCourse1 : "None") + ", " 
                           + (enrolledCourse2 != null ? enrolledCourse2 : "None"));
    }

    
    public void trackProgress() {
        System.out.println(getName() + "  tracking progress in the enrolled courses.");
    }


    public void enrollCourse(String courseName) {
        if (enrolledCourse1 == null) {
            enrolledCourse1 = courseName;
        } else if (enrolledCourse2 == null) {
            enrolledCourse2 = courseName;
        } else {
            System.out.println(getName() + " User has already enrolled in 2 courses.");
        }
    }
}
