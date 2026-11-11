package AB1;

public class Makrele extends Meerestier{
	public boolean frisst(Meerestier mt) {
		return mt instanceof Muschel;
	}
	
	public String toString() {
		return "Makrele";
	}

}
