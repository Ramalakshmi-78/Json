package Complex4;

import java.util.List;

public class Location {
	
	private List<Location> location;
	private String city;
	private String state;
	private String country;
	
	public Location() {}
	
	public Location(List<Location> location, String city, String state, String country) {
		super();
		this.location = location;
		this.city = city;
		this.state = state;
		this.country = country;
	}

	public List<Location> getLocation() {
		return location;
	}

	public String getCity() {
		return city;
	}

	public String getState() {
		return state;
	}

	public String getCountry() {
		return country;
	}

	public void setLocation(List<Location> location) {
		this.location = location;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public void setState(String state) {
		this.state = state;
	}

	public void setCountry(String country) {
		this.country = country;
	}

	@Override
	public String toString() {
		return "Location [location=" + location + ", city=" + city + ", state=" + state + ", country=" + country + "]";
	}
	
	
	
	
	
	
}
