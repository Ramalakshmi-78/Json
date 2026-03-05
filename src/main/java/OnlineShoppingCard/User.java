package OnlineShoppingCard;

public class User {
	
	private String id;
	private String name;
	private String email;
	public Address address;

	public User() {
	}

	public User(String id, String name, String email,Address add) {
		super();
		this.id = id;
		this.name = name;
		this.email = email;
		this.address = add;
	}

	public String getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public String getEmail() {
		return email;
	}

	public void setId(String id) {
		this.id = id;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public Address getAddress() {
		return address;
	}

	public void setAddress(Address address) {
		this.address = address;
	}
	

}
