package AB2;

public class Kreis<T extends Number> implements IFlaecheninhalt {
	private T radius;
	
	public Kreis() {
		
	}
	
	public Kreis(T r) {
		setRadius(r);
	}

	public T getRadius() {
		return radius;
	}

	public void setRadius(T radius) {
		this.radius = radius;
	}
	
	public double gibFlaecheninhalt() {
		return radius.doubleValue() * radius.doubleValue() * Math.PI;
	}

}
