public class Participation {

	public int hours;
	private ResearchAssociate researcher;
	private Project project;

	public Participation(ResearchAssociate researcher, Project project, int hours) {
		this.researcher = researcher;
		this.project = project;
		this.hours = hours;
	}

	public int getHours() {
		return this.hours;
	}

	public ResearchAssociate getResearcher() {
		return researcher;
	}

	public Project getProject() {
		return project;
	}

}
