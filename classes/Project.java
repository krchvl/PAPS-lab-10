import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Project {

	public String name;
	public Date start;
	public Date end;
	private List<Participation> participations = new ArrayList<Participation>();

	public Project(String name, Date start, Date end) {
		if (start != null && end != null && end.before(start)) {
			throw new IllegalArgumentException("End date must not be before start date");
		}
		this.name = name;
		this.start = start;
		this.end = end;
	}

	/**
	 * @param participation
	 */
	public void addParticipation(Participation participation) {
		if (participation == null) {
			throw new IllegalArgumentException("Participation must not be null");
		}
		if (!participations.contains(participation)) {
			participations.add(participation);
		}
	}

	public int getTotalHours() {
		int total = 0;
		for (Participation p : participations) {
			total += p.getHours();
		}
		return total;
	}

	public List<Participation> getParticipations() {
		return participations;
	}

}
