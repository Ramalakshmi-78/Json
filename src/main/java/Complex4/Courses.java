package Complex4;

import java.util.List;

public class Courses {
	
	private String courseId;
	private String title;
	private int credits;
	private Instructor instructor;
	private List<Students> students;
	
	public Courses() {}

	public Courses(String courseId, String title, int credits, Instructor instructor, List<Students> students) {
		super();
		this.courseId = courseId;
		this.title = title;
		this.credits = credits;
		this.instructor = instructor;
		this.students = students;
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

	public List<Students> getStudents() {
		return students;
	}

	public void setStudents(List<Students> students) {
		this.students = students;
	}

	@Override
	public String toString() {
		return "Courses [courseId=" + courseId + ", title=" + title + ", credits=" + credits + ", instructor="
				+ instructor + ", students=" + students + "]";
	}
	
}
