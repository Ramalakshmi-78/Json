package UniversityStudent;

import java.util.List;

public class Instructor {
	
	private Instructor instructor;
    private String id;
    private String name;
    
    public Instructor() {
    	
    }
    
	public Instructor(Instructor instructor, String id, String name) {
		super();
		this.instructor = instructor;
		this.id = id;
		this.name = name;
	}

	public Instructor getInstructor() {
		return instructor;
	}

	public String getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public void setInstructor(Instructor instructor) {
		this.instructor = instructor;
	}

	public void setId(String id) {
		this.id = id;
	}

	public void setName(String name) {
		this.name = name;
	}
	
	
    
    
	
}
