package Complex5;

public class Payment {

	private String method;
	private String transactionId;
	private int amount;
	public Payment() {
		// TODO Auto-generated constructor stub
	}
	public String getMethod() {
		return method;
	}
	public String getTransactionId() {
		return transactionId;
	}
	public int getAmount() {
		return amount;
	}
	public void setMethod(String method) {
		this.method = method;
	}
	public void setTransactionId(String transactionId) {
		this.transactionId = transactionId;
	}
	public void setAmount(int amount) {
		this.amount = amount;
	}
	@Override
	public String toString() {
		return "Payment [method=" + method + ", transactionId=" + transactionId + ", amount=" + amount + "]";
	}
	
	
}
