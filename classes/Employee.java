public abstract class Employee {

	public int ssNo;
	public String name;
	public String email;
	public static int counter;

	protected Employee(int ssNo, String name, String email) {
		this.ssNo = ssNo;
		this.name = name;
		this.email = email;
		counter++;
	}

	public String getName() {
		return this.name;
	}

	public String getEmail() {
		return this.email;
	}

	public static int getCounter() {
		return counter;
	}

	@Override
	public String toString() {
		return getClass().getSimpleName() + " " + name + " (ssNo=" + ssNo + ", " + email + ")";
	}

}
