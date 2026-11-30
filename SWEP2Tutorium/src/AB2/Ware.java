package AB2;

public abstract class Ware {
	private int preis;
	
	public Ware(int p) {
		setPreis(p);
	}

	public int getPreis() {
		return preis;
	}

	public void setPreis(int preis) {
		this.preis = preis;
	}
	
	public String toString() {
		return "\nWare hat folgenden Preis in Cent: " + preis;
	}
}
