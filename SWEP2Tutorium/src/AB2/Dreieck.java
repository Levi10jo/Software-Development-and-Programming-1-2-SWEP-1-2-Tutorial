package AB2;

public class Dreieck<T extends Number> implements IFlaecheninhalt {
	private T grundseite;
	private T hoehe;
	
	public Dreieck() {
		
	}
	
	public Dreieck(T g, T h) {
		setGrundseite(g);
		setHoehe(h);
	}

	public T getGrundseite() {
		return grundseite;
	}

	public void setGrundseite(T grundseite) {
		this.grundseite = grundseite;
	}

	public T getHoehe() {
		return hoehe;
	}

	public void setHoehe(T hoehe) {
		this.hoehe = hoehe;
	}
	
	public double gibFlaecheninhalt() {
		return 0.5 * grundseite.doubleValue() * hoehe.doubleValue();
	}
	

}
