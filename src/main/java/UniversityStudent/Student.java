package UniversityStudent;

import java.util.List;

public class Student {

	private List<Student> students;
	private String rollNo;
	private String name;
	private int year;
	
	public Student() {}
	
	public Student(List<Student> students, String rollNo, String name, int year) {
		super();
		this.students = students;
		this.rollNo = rollNo;
		this.name = name;
		this.year = year;
	}

	public List<Student> getStudents() {
		return students;
	}

	public String getRollNo() {
		return rollNo;
	}

	public String getName() {
		return name;
	}

	public int getYear() {
		return year;
	}

	public void setStudents(List<Student> students) {
		this.students = students;
	}

	public void setRollNo(String rollNo) {
		this.rollNo = rollNo;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setYear(int year) {
		this.year = year;
	}
	
	
	
	
	

}
