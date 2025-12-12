package JavaProject;

		public class Instructor extends User {

		    private String createdCourse1;
		    private String createdCourse2;

		    public Instructor(String name, String email, String userId) {
		        super(name, email, userId);
		    }

		    public void createCourse(String courseName) {
		        if (createdCourse1 == null) {
		            createdCourse1 = courseName;
		        } else if (createdCourse2 == null) {
		            createdCourse2 = courseName;
		        } else {
		            System.out.println(getName() + " cannot create more than 2 courses.");
		        }
		    }

			@Override
			public void viewProfile() {
				// TODO Auto-generated method stub
				
			}

		}