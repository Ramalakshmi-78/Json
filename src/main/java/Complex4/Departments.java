package Complex4;

import java.util.List;

public class Departments {

	private String name;
	private Head head;
	private List<Courses> courses;
	
	public Departments() {}

	public Departments( String name, Head head, List<Courses> courses) {
		super();
		this.name = name;
		this.head = head;
		this.courses = courses;
	}

	public String getName() {
		return name;
	}

	public Head getHead() {
		return head;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setHead(Head head) {
		this.head = head;
	}

	public List<Courses> getCourses() {
		return courses;
	}

	public void setCourses(List<Courses> courses) {
		this.courses = courses;
	}

	@Override
	public String toString() {
		return "Departments [name=" + name + ", head=" + head + ", courses=" + courses + "]";
	}
	
	
	
	
	
	
     
}
