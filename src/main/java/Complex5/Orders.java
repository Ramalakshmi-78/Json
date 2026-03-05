package Complex5;

import java.util.List;

public class Orders {
	private String orderId;
	private String date;
	private String status;
	private List<UserItems> items;
	private Payment payment;
	
	public Orders() {}

	public String getOrderId() {
		return orderId;
	}

	public String getDate() {
		return date;
	}

	public String getStatus() {
		return status;
	}

	public void setOrderId(String orderId) {
		this.orderId = orderId;
	}

	public void setDate(String date) {
		this.date = date;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public List<UserItems> getItems() {
		return items;
	}

	public void setItems(List<UserItems> items) {
		this.items = items;
	}

	
	public Payment getPayment() {
		return payment;
	}

	public void setPayment(Payment payment) {
		this.payment = payment;
	}

	@Override
	public String toString() {
		return "Orders [orderId=" + orderId + ", date=" + date + ", status=" + status + ", items=" + items
				+ ", payment=" + payment + "]";
	}
	
	
}
