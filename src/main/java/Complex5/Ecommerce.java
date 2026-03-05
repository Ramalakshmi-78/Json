package Complex5;

import java.util.List;

public class Ecommerce {

	private String ecommercePlatform;
	private List<UserDetails> users;
	
	public Ecommerce() {}

	public String getEcommercePlatform() {
		return ecommercePlatform;
	}

	
	public void setEcommercePlatform(String ecommercePlatform) {
		this.ecommercePlatform = ecommercePlatform;
	}

	
	public List<UserDetails> getUsers() {
		return users;
	}

	public void setUsers(List<UserDetails> users) {
		this.users = users;
	}

	@Override
	public String toString() {
		return "Ecommerce [ecommercePlatform=" + ecommercePlatform + ", users=" + users + "]";
	}
	
	
	
	
}
