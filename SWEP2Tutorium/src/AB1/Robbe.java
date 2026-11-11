package AB1;

public class Robbe extends Meerestier{
	public boolean frisst(Meerestier mt) {
		return mt instanceof Muschel || mt instanceof Makrele;
	}
	
	public String toString() {
		return "Robbe";
	}

}
