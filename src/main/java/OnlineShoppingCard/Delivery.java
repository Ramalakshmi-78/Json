package OnlineShoppingCard;

public class Delivery {
	private String type;
	private int estimatedDays;
	public Tracking tracking;
	public Delivery() {
		// TODO Auto-generated constructor stub
	}
	public String getType() {
		return type;
	}
	public int getEstimatedDays() {
		return estimatedDays;
	}
	public Tracking getTracking() {
		return tracking;
	}
	public void setType(String type) {
		this.type = type;
	}
	public void setEstimatedDays(int estimatedDays) {
		this.estimatedDays = estimatedDays;
	}
	public void setTracking(Tracking tracking) {
		this.tracking = tracking;
	}
	

}
