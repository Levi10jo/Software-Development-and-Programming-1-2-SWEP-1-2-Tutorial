package AB2;

public class Rechteck<T extends Number> implements IFlaecheninhalt {
	private T breite;
	private T hoehe;
	
	public Rechteck() {
		
	}
	
	public Rechteck(T b, T h) {
		breite = b;
		hoehe = h;
	}
	
	public T getBreite() {
		return breite;
	}
	public void setBreite(T breite) {
		this.breite = breite;
	}
	public T getHoehe() {
		return hoehe;
	}
	public void setHoehe(T hoehe) {
		this.hoehe = hoehe;
	}
	
	public double gibFlaecheninhalt() {
		return breite.doubleValue() * hoehe.doubleValue();
	}
	

}
