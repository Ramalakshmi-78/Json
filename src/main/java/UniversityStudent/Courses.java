package UniversityStudent;

import java.util.List;

public class Courses {

	private List<String> courses;
	private String courseId;
	private String title;
	private int credits;
	private Instructor instructor;
	private List<Student> students;
	
	public Courses() {}
	
	public Courses(List<String> courses, String courseId, String title, int credits, Instructor instructor,
			List<Student> students) {
		super();
		this.courses = courses;
		this.courseId = courseId;
		this.title = title;
		this.credits = credits;
		this.instructor = instructor;
		this.students = students;
	}

	public List<String> getCourses() {
		return courses;
	}

	public String getCourseId() {
		return courseId;
	}

	public String getTitle() {
		return title;
	}

	public int getCredits() {
		return credits;
	}

	public Instructor getInstructor() {
		return instructor;
	}

	public List<Student> getStudents() {
		return students;
	}

	public void setCourses(List<String> courses) {
		this.courses = courses;
	}

	public void setCourseId(String courseId) {
		this.courseId = courseId;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public void setCredits(int credits) {
		this.credits = credits;
	}

	public void setInstructor(Instructor instructor) {
		this.instructor = instructor;
	}

	public void setStudents(List<Student> students) {
		this.students = students;
	}
	
	
	
	
	
	
	
	
	
	
	
	
}
