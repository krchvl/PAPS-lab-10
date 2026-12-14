public class Course {

	public String name;
	public int id;
	public float hours;

	public Course(int id, String name, float hours) {
		this.id = id;
		this.name = name;
		this.hours = hours;
	}

	@Override
	public String toString() {
		return "Course #" + id + " " + name + " (" + hours + " h/week)";
	}

}
