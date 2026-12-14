import java.util.ArrayList;
import java.util.List;

public class Institute {

	public String name;
	public String address;
	private List<ResearchAssociate> researchers = new ArrayList<ResearchAssociate>();

	public Institute(String name, String address) {
		this.name = name;
		this.address = address;
	}

	/**
	 * Adds a researcher to the institute (both sides are kept in sync).
	 * @param researcher
	 */
	public void addResearcher(ResearchAssociate researcher) {
		if (researcher == null) {
			throw new IllegalArgumentException("Researcher must not be null");
		}
		if (!researchers.contains(researcher)) {
			researchers.add(researcher);
			researcher.attachToInstitute(this);
		}
	}

	public List<ResearchAssociate> getResearchers() {
		return researchers;
	}

}
