package Complex4;

import java.util.List;

public class Students {

	private String rollNo;
	private String name;
	private int year;
	private Marks marks;
	
	public Students() {
		// TODO Auto-generated constructor stub
	}

	
	public Students( String rollNo, String name, int year, Marks marks) {
		super();
		this.rollNo = rollNo;
		this.name = name;
		this.year = year;
		this.marks = marks;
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

	public Marks getMarks() {
		return marks;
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

	public void setMarks(Marks marks) {
		this.marks = marks;
	}


	@Override
	public String toString() {
		return "Students [rollNo=" + rollNo + ", name=" + name + ", year=" + year + ", marks=" + marks + "]";
	}
	
	
}
