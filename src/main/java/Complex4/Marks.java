package Complex4;

public class Marks {

    private int midterm;
    private int finalterm;
    
	public Marks() {
		// TODO Auto-generated constructor stub
	}

	public Marks( int midterm, int finalterm) {
		super();
		this.midterm = midterm;
		this.finalterm = finalterm;
	}

	public int getMidterm() {
		return midterm;
	}

	public int getFinalterm() {
		return finalterm;
	}

	public void setMidterm(int midterm) {
		this.midterm = midterm;
	}

	public void setFinalterm(int finalterm) {
		this.finalterm = finalterm;
	}

	@Override
	public String toString() {
		return "Marks [midterm=" + midterm + ", finalterm=" + finalterm + "]";
	}
	
	

}
