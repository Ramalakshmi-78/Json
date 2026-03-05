package CrmSystem;

public class Opportunities {

	private String id;
	private int value;
	private String stage;
	private String expectedCloseDate;
	private String assignedTo;
	
	public Opportunities() {
		// TODO Auto-generated constructor stub
	}

	public String getId() {
		return id;
	}

	public int getValue() {
		return value;
	}

	public String getStage() {
		return stage;
	}

	public String getExpectedCloseDate() {
		return expectedCloseDate;
	}

	public String getAssignedTo() {
		return assignedTo;
	}

	public void setId(String id) {
		this.id = id;
	}

	public void setValue(int value) {
		this.value = value;
	}

	public void setStage(String stage) {
		this.stage = stage;
	}

	public void setExpectedCloseDate(String expectedCloseDate) {
		this.expectedCloseDate = expectedCloseDate;
	}

	public void setAssignedTo(String assignedTo) {
		this.assignedTo = assignedTo;
	}
	
	

}

