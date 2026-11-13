package entitiesP1;

public class PeopleDate {
	
	private char gen;
	private double height;
	
	public PeopleDate (char gen, double height) {
		this.gen = gen;
		this.height = height;
	}
	
	public char getGen() {
		return gen;
	}
	
	public double getheight() {
		return height;
		
	}
	
	public boolean isMale() {
		return gen == 'M';
	}
	
	public boolean isFemale() {
		return gen == 'F';
	}

}
