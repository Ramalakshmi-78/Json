package EmployeeManagement;

import java.util.List;

public class Company {
	
	private String company;
	private List<Employees> employees;
	
	public String getCompany() {
		return company;
	}
	public List<Employees> getEmployees() {
		return employees;
	}
	public void setCompany(String company) {
		this.company = company;
	}
	public void setEmployees(List<Employees> employees) {
		this.employees = employees;
	}
	
	

}
