package AB2;

public class Warenkorb {
	private Bestellposition<?>[] bestellpositionen = new Bestellposition<?>[10];
	private int bestellwert;
	
	public Warenkorb() {
	}

	public int getBestellwert() {
		return bestellwert;
	}
	
	public void addBestellposition(Bestellposition<?> bestellposition) {
		for(int i = 0; i < bestellpositionen.length; i++) {
			if(bestellpositionen[i]==null) {
				bestellpositionen[i] = bestellposition;
				return;
			}
		}
		System.out.println("Warenkorb ist voll!!");
	}
	
	public void aktualisiereBestellwert() {
		int summe = 0; //Hilfsvariable weil wir was summieren müssen
		for(int i = 0; i < bestellpositionen.length; i++) {
			if(bestellpositionen[i] != null) summe += bestellpositionen[i].berechneBestellwert();
		}
		bestellwert = summe;
	}
	
	public String toString() {
		String anfang =  "Warenkorb hat folgende Bestellpositionen:\n";
		String zusammenfuehren = "";
		for(int i = 0; i < bestellpositionen.length; i++) {
			if(bestellpositionen[i] != null) {
				zusammenfuehren += bestellpositionen[i].toString() + "\n";
			}
		}
		zusammenfuehren += "Mit dem Bestellwert: " +bestellwert;
		return zusammenfuehren;
	}

}
