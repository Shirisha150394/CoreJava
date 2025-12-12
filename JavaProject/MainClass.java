package JavaProject;

public class MainClass {

	public static void main(String[] args) {
		class LMS {
		    public static void main(String[] args) {
		        
		        Student student1 = new Student("peter", "peter@example.com", "100");
		        Student student2 = new Student("pandu", "pandu@example.com", "105");

		        student1.enrollCourse("Basics of Java");
		        student2.enrollCourse("Core java");

		        
		        Instructor instructor1 = new Instructor("Malli", "Malli@example.com", "I103");
		        Instructor instructor2 = new Instructor("Prof. Bob", "bob@example.com", "I101");

		        instructor1.createCourse("Basics of Java");
		        instructor2.createCourse("Core Java");
		        
		        
		        Admin admin = new Admin("Admin User", "admin@example.com", "105");

		        student1.viewProfile();
		        student2.viewProfile();
		        instructor1.viewProfile();
		        instructor2.viewProfile();
		        admin.viewProfile();

		        
		        student1.trackProgress();
		        student2.trackProgress();

		       
		        admin.removeUser(student2);

		     
		        Course course1 = new Course("Basics of Java", 20, 30);
		        Course course2 = new Course("Core Java");
		        course1.showCourseDetails();
		        course2.showCourseDetails();
		    }
		}

	}

}
