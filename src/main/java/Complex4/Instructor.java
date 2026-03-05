package Complex4;

public class Instructor {
	
	private String name;
	private String email;
	
	public Instructor() {
		// TODO Auto-generated constructor stub
	}

	public Instructor( String name, String email) {
		super();
	
		this.name = name;
		this.email = email;
	}

	public String getName() {
		return name;
	}

	public String getEmail() {
		return email;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	@Override
	public String toString() {
		return "Instructor [name=" + name + ", email=" + email + "]";
	}
	
	

}
