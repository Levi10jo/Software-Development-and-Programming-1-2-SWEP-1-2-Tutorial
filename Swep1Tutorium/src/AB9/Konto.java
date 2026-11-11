package AB9;

public class Konto implements IWert{
	
	private int saldo;
	
	public Konto(int saldo) {
		this.saldo = saldo;
		
		
		
	}

	public int gibWert() {
		return saldo;
	}
	
	public String toString() {
		return "Konto mit den Eigenschaften:\n" + "Saldo: " + saldo;
	}
}
