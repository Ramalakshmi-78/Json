package UniversityStudent;

import java.util.List;

public class University1 {

	private String university;
	private List<Departments1> departments;
	
	public University1() {}
	
	public University1(String university, List<Departments1> departments) {
		super();
		this.university = university;
		this.departments = departments;
	}
	public String getUniversity() {
		return university;
	}
	public List<Departments1> getDepartments() {
		return departments;
	}
	public void setUniversity(String university) {
		this.university = university;
	}
	public void setDepartments(List<Departments1> departments) {
		this.departments = departments;
	}
	
	
}
