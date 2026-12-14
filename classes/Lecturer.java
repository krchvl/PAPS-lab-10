import java.util.ArrayList;
import java.util.List;

public class Lecturer extends ResearchAssociate {

	private List<Course> courses = new ArrayList<Course>();

	public Lecturer(int ssNo, String name, String email, String fieldOfStudy) {
		super(ssNo, name, email, fieldOfStudy);
	}

	/**
	 * @param course
	 */
	public void assignCourse(Course course) {
		if (course == null) {
			throw new IllegalArgumentException("Course must not be null");
		}
		if (!courses.contains(course)) {
			courses.add(course);
		}
	}

	public List<Course> getCourses() {
		return courses;
	}

}
