package AB3;

public class Konto implements Comparable<Konto>{
	private String kontoNummer;
	private int kontoStand;
	
	public Konto(String kN, int kS) {
		setKontoNummer(kN);
		setKontoStand(kS);
	}

	public String getKontoNummer() {
		return kontoNummer;
	}

	public void setKontoNummer(String kontoNummer) {
		this.kontoNummer = kontoNummer;
	}

	public int getKontoStand() {
		return kontoStand;
	}

	public void setKontoStand(int kontoStand) {
		this.kontoStand = kontoStand;
	}
	
	public String toString() {
		return "Konto hat folgende Kontonummer und folgenden Kontostand:\nKontonummer: " +kontoNummer+ "\nKontostand: " +kontoStand;
	}

	@Override
	public int compareTo(Konto o) {
		return this.getKontoStand() - o.getKontoStand();
	}

}
