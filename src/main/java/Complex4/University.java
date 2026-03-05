package Complex4;

import java.util.List;

public class University {
	
	private String university;
	private Location location;
	private List<Departments> departments;
	private List<Courses> courses;    
	private List<Students> students;
	
	public University() {}
	
	public University(String university, Location location, List<Departments> departments, List<Courses> courses,
			List<Students> students) {
		super();
		this.university = university;
		this.location = location;
		this.departments = departments;
		this.courses = courses;
		this.students = students;
	}

		public String getUniversity() {
		return university;
	}

	public Location getLocation() {
		return location;
	}

	public void setUniversity(String university) {
		this.university = university;
	}

	public void setLocation(Location location) {
		this.location = location;
	}

	public List<Departments> getDepartments() {
		return departments;
	}

	public List<Courses> getCourses() {
		return courses;
	}

	public List<Students> getStudents() {
		return students;
	}

	public void setDepartments(List<Departments> departments) {
		this.departments = departments;
	}

	public void setCourses(List<Courses> courses) {
		this.courses = courses;
	}

	public void setStudents(List<Students> students) {
		this.students = students;
	}

	@Override
	public String toString() {
		return "University [university=" + university + ", location=" + location + ", departments=" + departments
				+ ", courses=" + courses + ", students=" + students + "]";
	}
	
	

	
}
