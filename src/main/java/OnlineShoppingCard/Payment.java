package OnlineShoppingCard;

public class Payment {

	private String method;
	private String status;
	private String transactionId;
	public Payment() {
		// TODO Auto-generated constructor stub
	}
	public String getMethod() {
		return method;
	}
	public String getStatus() {
		return status;
	}
	public String getTransactionId() {
		return transactionId;
	}
	public void setMethod(String method) {
		this.method = method;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public void setTransactionId(String transactionId) {
		this.transactionId = transactionId;
	}

}
