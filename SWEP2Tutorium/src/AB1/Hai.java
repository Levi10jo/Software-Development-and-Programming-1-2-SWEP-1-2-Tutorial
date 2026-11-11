package AB1;

public class Hai extends Meerestier{
	public boolean frisst(Meerestier mt) {	
		return mt instanceof Makrele || mt instanceof Robbe;
	}
	
	public String toString() {
		return "Hai";
	}
	
	

}
