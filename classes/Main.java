import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Scanner;


public class Main {

	private static final Scanner IN = new Scanner(System.in);
	private static final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("dd.MM.yyyy");

	private static Faculty faculty;
	private static final List<Employee> employees = new ArrayList<Employee>();
	private static final List<ResearchAssociate> researchers = new ArrayList<ResearchAssociate>();
	private static final List<Lecturer> lecturers = new ArrayList<Lecturer>();
	private static final List<Project> projects = new ArrayList<Project>();
	private static final List<Course> courses = new ArrayList<Course>();

	public static void main(String[] args) {
		DATE_FORMAT.setLenient(false);

		System.out.println("===University===");
		faculty = new Faculty(readLine("Faculty name: "));

		boolean running = true;
		while (running) {
			printMenu();
			int choice = readInt("Your choice: ");
			try {
				switch (choice) {
					case 1:  addInstitute(); break;
					case 2:  addAdministrativeEmployee(); break;
					case 3:  addResearchAssociate(); break;
					case 4:  addLecturer(); break;
					case 5:  setDean(); break;
					case 6:  attachToInstitute(); break;
					case 7:  addProject(); break;
					case 8:  joinProject(); break;
					case 9:  addCourse(); break;
					case 10: assignCourse(); break;
					case 11: printReport(); break;
					case 12: loadDemoData(); break;
					case 0:  running = false; break;
					default: System.out.println("Unknown option.");
				}
			} catch (IllegalArgumentException e) {
				System.out.println("Error: " + e.getMessage());
			}
		}
		System.out.println("Bye.");
	}

	private static void printMenu() {
		System.out.println();
		System.out.println("---------------- MENU ----------------");
		System.out.println(" 1  Add institute to faculty");
		System.out.println(" 2  Add administrative employee");
		System.out.println(" 3  Add research associate");
		System.out.println(" 4  Add lecturer");
		System.out.println(" 5  Set dean of faculty");
		System.out.println(" 6  Attach researcher to institute");
		System.out.println(" 7  Add project");
		System.out.println(" 8  Researcher joins project (hours)");
		System.out.println(" 9  Add course");
		System.out.println("10  Assign course to lecturer");
		System.out.println("11  Print full report");
		System.out.println("12  Load demo data");
		System.out.println(" 0  Exit");
	}

	private static void addInstitute() {
		String name = readLine("Institute name: ");
		String address = readLine("Institute address: ");
		faculty.addInstitute(new Institute(name, address));
		System.out.println("Institute added.");
	}

	private static void addAdministrativeEmployee() {
		int ssNo = readInt("Social security number: ");
		String name = readLine("Name: ");
		String email = readLine("E-mail: ");
		employees.add(new AdministrativeEmployee(ssNo, name, email));
		System.out.println("Administrative employee added.");
	}

	private static void addResearchAssociate() {
		int ssNo = readInt("Social security number: ");
		String name = readLine("Name: ");
		String email = readLine("E-mail: ");
		String field = readLine("Field of study: ");
		ResearchAssociate r = new ResearchAssociate(ssNo, name, email, field);
		employees.add(r);
		researchers.add(r);
		System.out.println("Research associate added.");
	}

	private static void addLecturer() {
		int ssNo = readInt("Social security number: ");
		String name = readLine("Name: ");
		String email = readLine("E-mail: ");
		String field = readLine("Field of study: ");
		Lecturer l = new Lecturer(ssNo, name, email, field);
		employees.add(l);
		researchers.add(l);
		lecturers.add(l);
		System.out.println("Lecturer added.");
	}

	private static void setDean() {
		Employee e = pick("Choose the dean", employees);
		if (e == null) return;
		faculty.setDean(e);
		System.out.println("Dean of " + faculty.name + " is now " + e.getName() + ".");
	}

	private static void attachToInstitute() {
		ResearchAssociate r = pick("Choose researcher", researchers);
		if (r == null) return;
		Institute i = pick("Choose institute", faculty.getInstitutes());
		if (i == null) return;
		r.attachToInstitute(i);
		System.out.println(r.getName() + " attached to " + i.name + ".");
	}

	private static void addProject() {
		String name = readLine("Project name: ");
		Date start = readDate("Start date (dd.MM.yyyy): ");
		Date end = readDate("End date (dd.MM.yyyy): ");
		projects.add(new Project(name, start, end));
		System.out.println("Project added.");
	}

	private static void joinProject() {
		ResearchAssociate r = pick("Choose researcher", researchers);
		if (r == null) return;
		Project p = pick("Choose project", projects);
		if (p == null) return;
		int hours = readInt("Hours: ");
		r.joinProject(p, hours);
		System.out.println(r.getName() + " joined " + p.name + " for " + hours + " h.");
	}

	private static void addCourse() {
		int id = readInt("Course ID: ");
		String name = readLine("Course name: ");
		float hours = readFloat("Hours per week: ");
		courses.add(new Course(id, name, hours));
		System.out.println("Course added.");
	}

	private static void assignCourse() {
		Lecturer l = pick("Choose lecturer", lecturers);
		if (l == null) return;
		Course c = pick("Choose course", courses);
		if (c == null) return;
		l.assignCourse(c);
		System.out.println(l.getName() + " now teaches " + c.name + ".");
	}

	private static void printReport() {
		System.out.println();
		System.out.println("================ REPORT ================");
		System.out.println("Faculty: " + faculty.name);
		Employee dean = faculty.getDean();
		System.out.println("Dean: " + (dean == null ? "<not set>" : dean));
		System.out.println("Total number of employees: " + Employee.getCounter());

		System.out.println();
		System.out.println("Institutes (" + faculty.getInstitutes().size() + "):");
		for (Institute i : faculty.getInstitutes()) {
			System.out.println("  * " + i.name + ", " + i.address);
			for (ResearchAssociate r : i.getResearchers()) {
				System.out.println("      - " + r + ", field: " + r.fieldOfStudy);
			}
		}

		System.out.println();
		System.out.println("Employees (" + employees.size() + "):");
		for (Employee e : employees) {
			System.out.println("  * " + e);
		}

		System.out.println();
		System.out.println("Researchers:");
		for (ResearchAssociate r : researchers) {
			System.out.print("  * " + r.getName() + ": institutes=" + r.getInstitutes().size());
			if (r.getInstitutes().isEmpty()) {
				System.out.print(" (WARNING: must be attached to at least one institute)");
			}
			System.out.println();
			for (Participation p : r.getParticipations()) {
				System.out.println("      project '" + p.getProject().name + "' - " + p.getHours() + " h");
			}
		}

		System.out.println();
		System.out.println("Projects:");
		for (Project p : projects) {
			System.out.println("  * " + p.name + " [" + DATE_FORMAT.format(p.start) + " - "
					+ DATE_FORMAT.format(p.end) + "], total hours: " + p.getTotalHours());
		}

		System.out.println();
		System.out.println("Lecturers and courses:");
		for (Lecturer l : lecturers) {
			System.out.println("  * " + l.getName());
			for (Course c : l.getCourses()) {
				System.out.println("      teaches " + c);
			}
		}
		System.out.println("========================================");
	}

	private static void loadDemoData() {
		Institute cs = new Institute("Computer Science", "Main st. 1");
		Institute math = new Institute("Mathematics", "Main st. 2");
		faculty.addInstitute(cs);
		faculty.addInstitute(math);

		AdministrativeEmployee admin = new AdministrativeEmployee(1001, "Anna Petrova", "anna@uni.edu");
		ResearchAssociate ivan = new ResearchAssociate(1002, "Ivan Sidorov", "ivan@uni.edu", "Databases");
		Lecturer olga = new Lecturer(1003, "Olga Smirnova", "olga@uni.edu", "Algorithms");
		employees.add(admin);
		employees.add(ivan);
		employees.add(olga);
		researchers.add(ivan);
		researchers.add(olga);
		lecturers.add(olga);

		faculty.setDean(olga);
		ivan.attachToInstitute(cs);
		olga.attachToInstitute(cs);
		olga.attachToInstitute(math);

		Project p = new Project("Smart Campus", date("01.09.2026"), date("31.05.2027"));
		projects.add(p);
		ivan.joinProject(p, 120);
		olga.joinProject(p, 80);

		Course c1 = new Course(101, "Object-Oriented Programming", 4f);
		Course c2 = new Course(102, "Discrete Mathematics", 3f);
		courses.add(c1);
		courses.add(c2);
		olga.assignCourse(c1);
		olga.assignCourse(c2);

		System.out.println("Demo data loaded. Choose 11 to see the report.");
	}

	private static Date date(String text) {
		try {
			return DATE_FORMAT.parse(text);
		} catch (ParseException e) {
			throw new IllegalArgumentException("Bad date: " + text);
		}
	}

	private static <T> T pick(String title, List<T> items) {
		if (items.isEmpty()) {
			System.out.println("Nothing to choose from yet - add some first.");
			return null;
		}
		System.out.println(title + ":");
		for (int i = 0; i < items.size(); i++) {
			System.out.println("  " + (i + 1) + ") " + describe(items.get(i)));
		}
		while (true) {
			int n = readInt("Number (1-" + items.size() + "): ");
			if (n >= 1 && n <= items.size()) {
				return items.get(n - 1);
			}
			System.out.println("Out of range.");
		}
	}

	private static String describe(Object o) {
		if (o instanceof Institute) return ((Institute) o).name;
		if (o instanceof Project) return ((Project) o).name;
		return String.valueOf(o);
	}

	private static String readLine(String prompt) {
		while (true) {
			System.out.print(prompt);
			if (!IN.hasNextLine()) {
				System.out.println();
				System.out.println("End of input.");
				System.exit(0);
			}
			String s = IN.nextLine().trim();
			if (!s.isEmpty()) {
				return s;
			}
			System.out.println("Value must not be empty.");
		}
	}

	private static int readInt(String prompt) {
		while (true) {
			try {
				return Integer.parseInt(readLine(prompt));
			} catch (NumberFormatException e) {
				System.out.println("Please enter an integer.");
			}
		}
	}

	private static float readFloat(String prompt) {
		while (true) {
			try {
				return Float.parseFloat(readLine(prompt).replace(',', '.'));
			} catch (NumberFormatException e) {
				System.out.println("Please enter a number.");
			}
		}
	}

	private static Date readDate(String prompt) {
		while (true) {
			try {
				return DATE_FORMAT.parse(readLine(prompt));
			} catch (ParseException e) {
				System.out.println("Please use the format dd.MM.yyyy.");
			}
		}
	}

}
