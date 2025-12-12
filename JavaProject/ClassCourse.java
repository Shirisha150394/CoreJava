package JavaProject;

class Course {
    private String title;
    private int durationInHours;
    public final int maxStudents;

    // Constructor 1 (with all fields)
    public Course(String title, int durationInHours, int maxStudents) {
        this.title = title;
        this.durationInHours = durationInHours;
        this.maxStudents = maxStudents;
    }

    // Constructor 2 (with only title)
    public Course(String title) {
        this.title = title;
        this.durationInHours = 10; // Default duration
        this.maxStudents = 30; // Default max students
    }

    // Method to show course details
    public void showCourseDetails() {
        System.out.println("Course Title: " + title);
        System.out.println("Duration: " + durationInHours + " hours");
        System.out.println("Max Students: " + maxStudents);
    }
}