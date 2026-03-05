package OnlineShoppingCard;

import java.io.File;

public class Items {

	private String productId;
	private String name;
	private double price;
	private int quantity;
	public Warranty warranty;
	
	public Warranty getWarranty() {
		return warranty;
	}
	public void setWarranty(Warranty warranty) {
		this.warranty = warranty;
	}
	public Items() {
		// TODO Auto-generated constructor stub
	}
	public String getProductId() {
		return productId;
	}
	public String getName() {
		return name;
	}
	public double getPrice() {
		return price;
	}
	public int getQuantity() {
		return quantity;
	}
	public void setProductId(String productId) {
		this.productId = productId;
	}
	public void setName(String name) {
		this.name = name;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	
	
	

}
