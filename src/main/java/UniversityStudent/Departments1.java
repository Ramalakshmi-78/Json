package UniversityStudent;

import java.util.List;

public class Departments1 {

	private List<Departments1> departments;
	private String deptId;
    private String name;
    private List<Courses> courses;
    
    public Departments1() {}
	public Departments1(List<Departments1> departments, String deptId, String name, List<Courses> courses) {
		super();
		this.departments = departments;
		this.deptId = deptId;
		this.name = name;
		this.courses = courses;
	}

	public List<Departments1> getDepartments() {
		return departments;
	}

	public String getDeptId() {
		return deptId;
	}

	public String getName() {
		return name;
	}

	public List<Courses> getCourses() {
		return courses;
	}

	public void setDepartments(List<Departments1> departments) {
		this.departments = departments;
	}

	public void setDeptId(String deptId) {
		this.deptId = deptId;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setCourses(List<Courses> courses) {
		this.courses = courses;
	}
	
	
    
    
}
