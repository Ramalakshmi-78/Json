package SerializeDeserialize;

import java.io.Serializable;
import java.util.List;

public class Details implements Serializable {

	private String name;
	private int id;
	
	public Details() {
		// TODO Auto-generated constructor stub
	}
	
	public Details(String string, int i) {
		super();
		this.name = string;
		this.id = i;
	}


	public String getName() {
		return name;
	}

	public int getId() {
		return id;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setId(int id) {
		this.id = id;
	}
	
	

}
