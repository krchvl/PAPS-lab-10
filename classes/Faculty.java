import java.util.ArrayList;
import java.util.List;

public class Faculty {

	public Employee dean;
	public String name;
	private List<Institute> institutes = new ArrayList<Institute>();

	public Faculty(String name) {
		this.name = name;
	}

	/**
	 * @param dean
	 */
	public void setDean(Employee dean) {
		if (dean == null) {
			throw new IllegalArgumentException("Dean must not be null");
		}
		this.dean = dean;
	}

	public Employee getDean() {
		return this.dean;
	}

	/**
	 * @param institute
	 */
	public void addInstitute(Institute institute) {
		if (institute == null) {
			throw new IllegalArgumentException("Institute must not be null");
		}
		if (!institutes.contains(institute)) {
			institutes.add(institute);
		}
	}

	public List<Institute> getInstitutes() {
		return institutes;
	}

}
