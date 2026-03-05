package Complex5;

public class UserAddress {

	private String street;
	private String city;
	private String pincode;
	private String country;
	
	public UserAddress() {}

	public String getStreet() {
		return street;
	}

	public String getCity() {
		return city;
	}

	public String getPincode() {
		return pincode;
	}

	public String getCountry() {
		return country;
	}

	public void setStreet(String street) {
		this.street = street;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public void setPincode(String pincode) {
		this.pincode = pincode;
	}

	public void setCountry(String country) {
		this.country = country;
	}

	@Override
	public String toString() {
		return "UserAddress [street=" + street + ", city=" + city + ", pincode=" + pincode + ", country=" + country
				+ "]";
	}
	
	
}
