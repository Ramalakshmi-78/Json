package EmployeeManagement;

import java.util.List;

public class Employees {

	private int id;
	private String name;
	private String role;
	private List<String> skills;
	private List<Projects> projects;
	
	public Employees() {}
	public Employees(int id, String name, String role,List<String> skills,List<Projects> project) {
		super();
		this.id = id;
		this.name = name;
		this.role = role;
		this.skills = skills;
		this.projects = project;
	}

	public List<Projects> getProjects() {
		return projects;
	}
	public void setProjects(List<Projects> project) {
		this.projects = project;
	}
	public int getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public String getRole() {
		return role;
	}

	public void setId(int id) {
		this.id = id;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setRole(String role) {
		this.role = role;
	}

	public List<String> getSkills() {
		return skills;
	}

	public void setSkills(List<String> skills) {
		this.skills = skills;
	}
	
	
	
	
	
}
