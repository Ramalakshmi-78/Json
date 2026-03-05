package OnlineShoppingCard;

import java.util.List;

public class Cart {

	private String cartId;
	private User user;
	private List<Items> items;
	private Payment payment;
	private Delivery delivery;
	
	public Cart() {
		// TODO Auto-generated constructor stub
	}

	public Cart(String cartId,User user, List<Items> items, Payment payment, Delivery delivery) {
		super();
		this.cartId = cartId;
		this.user = user;
		this.items = items;
		this.payment = payment;
		this.delivery = delivery;
	}

	public String getCartId() {
		return cartId;
	}

	public void setCardId(String cartId) {
		this.cartId = cartId;
	}

	public User getUser() {
		return user;
	}

	public List<Items> getItems() {
		return items;
	}

	public Payment getPayment() {
		return payment;
	}

	public Delivery getDelivery() {
		return delivery;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public void setItem(List<Items> items) {
		this.items = items;
	}

	public void setPayment(Payment payment) {
		this.payment = payment;
	}

	public void setDelivery(Delivery delivery) {
		this.delivery = delivery;
	}
	


}
