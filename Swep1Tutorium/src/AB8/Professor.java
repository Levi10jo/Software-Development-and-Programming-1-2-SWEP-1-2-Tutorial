package AB8;

public class Professor extends Hochschulangehoeriger implements IGehaltsempfaenger{
	private int personnr;
	
	
	public boolean groesser(Object obj) {
		return true;
	}
	
	public int gibBruttoGehalt() {
		return 1;
	}
	
	public String sageEtwas() {
		return "Hallo ich sage etwas Kindklasse";
	}

	

}
