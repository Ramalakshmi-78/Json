package EmployeeManagement;

import java.util.List;

public class Projects {
	
	private String projectId;
    private String title;
    private int durationMonths;
    public List<Team> team;
    
	public String getProjectId() {
		return projectId;
	}
	public String getTitle() {
		return title;
	}
	public int getDurationMonths() {
		return durationMonths;
	}
	public void setProjectId(String projectId) {
		this.projectId = projectId;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public void setDurationMonths(int durationMonths) {
		this.durationMonths = durationMonths;
	}
	public List<Team> getTeam() {
		return team;
	}
	public void setTeam(List<Team> team) {
		this.team = team;
	}
    
    


}
