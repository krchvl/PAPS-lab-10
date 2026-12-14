import java.util.ArrayList;
import java.util.List;

public class ResearchAssociate extends Employee {

	public String fieldOfStudy;
	private List<Institute> institutes = new ArrayList<Institute>();
	private List<Participation> participations = new ArrayList<Participation>();

	public ResearchAssociate(int ssNo, String name, String email, String fieldOfStudy) {
		super(ssNo, name, email);
		this.fieldOfStudy = fieldOfStudy;
	}

	/**
	 * Attaches the researcher to an institute (both sides are kept in sync).
	 * @param institute
	 */
	public void attachToInstitute(Institute institute) {
		if (institute == null) {
			throw new IllegalArgumentException("Institute must not be null");
		}
		if (!institutes.contains(institute)) {
			institutes.add(institute);
			institute.addResearcher(this);
		}
	}

	/**
	 * Involves the researcher in a project for the given number of hours.
	 * @param project
	 * @param hours
	 */
	public void joinProject(Project project, int hours) {
		if (project == null) {
			throw new IllegalArgumentException("Project must not be null");
		}
		if (hours <= 0) {
			throw new IllegalArgumentException("Hours must be positive");
		}
		Participation participation = new Participation(this, project, hours);
		participations.add(participation);
		project.addParticipation(participation);
	}

	public List<Project> getProjects() {
		List<Project> result = new ArrayList<Project>();
		for (Participation p : participations) {
			result.add(p.getProject());
		}
		return result;
	}

	public List<Institute> getInstitutes() {
		return institutes;
	}

	public List<Participation> getParticipations() {
		return participations;
	}

}
