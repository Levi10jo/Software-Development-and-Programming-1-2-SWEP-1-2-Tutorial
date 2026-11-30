package AB2;

public class Quadrat<T extends Number> implements IFlaecheninhalt {
	private T seite;
	
	public Quadrat() {
		
	}
	
	public Quadrat(T seite) {
		this.seite = seite;	}

	public T getSeite() {
		return seite;
	}

	public void setSeite(T seite) {
		this.seite = seite;
	}
	
	public double gibFlaecheninhalt() {
		return seite.doubleValue() * seite.doubleValue();
	}
	

}
