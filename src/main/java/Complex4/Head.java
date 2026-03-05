package Complex4;

import java.util.List;

public class Head {

	private List<Head> head;
	private String name;
	private String email;
	private String phone;
	
	public Head() {}

	public Head(List<Head> head, String name, String email, String phone) {
		super();
		this.head = head;
		this.name = name;
		this.email = email;
		this.phone = phone;
	}

	public List<Head> getHead() {
		return head;
	}

	public String getName() {
		return name;
	}

	public String getEmail() {
		return email;
	}

	public String getPhone() {
		return phone;
	}

	public void setHead(List<Head> head) {
		this.head = head;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	@Override
	public String toString() {
		return "Head [head=" + head + ", name=" + name + ", email=" + email + ", phone=" + phone + "]";
	}
	
	
	
	 
}
