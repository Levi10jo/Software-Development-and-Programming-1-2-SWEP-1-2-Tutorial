package AB2;

public class Bestellposition<T extends Ware>{
	private T ware;
	private int bestellmenge;
	
	public Bestellposition(T w, int bm) {
		setWare(w);
		setBestellmenge(bm);
	}

	public T getWare() {
		return ware;
	}

	public void setWare(T ware) {
		this.ware = ware;
	}

	public int getBestellmenge() {
		return bestellmenge;
	}

	public void setBestellmenge(int bestellmenge) {
		this.bestellmenge = bestellmenge;
	}
	
	public int berechneBestellwert() {
		return ware.getPreis() * bestellmenge;
	}
	
	public int berechneDifferenz(Bestellposition<?> pos){ //falls man T statt ? benutzen würde, dann könne man nur vom gleichen Typen die Differenz bestimmen
		return pos.berechneBestellwert() - this.berechneBestellwert();
	}
	
	public String toString() {
		return "Bestellposition mit:\nWare: " +ware+ "\nBestellmenge: " + bestellmenge;
	}

}
