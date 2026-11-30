package AB2;

public class WarenkorbTest {
	public static void main(String[] args) {
		Buch[] buecher = {new Buch("HarryPotter","JK Rowling",20), new Buch("Als der Weihnachtsmann vom Himmel fiel","Cornerlius Adel",39),
				new Buch("Tschick","Leya Kaufmann",15)};
		int random1 = (int) (Math.random() * 3);
		Buch randomBook = buecher[random1];
		Bestellposition<Buch> position1 = new Bestellposition<Buch>(randomBook,2);
		Warenkorb korb = new Warenkorb();
		korb.addBestellposition(position1);
		SD_Karte[] karten = {new SD_Karte("Levent",20,80), new SD_Karte("Tobias",40,40)};
		int random2 = (int) (Math.random() * 2);
		SD_Karte randomCard1 = karten[random2];
		int random3 = (int) (Math.random() * 2);
		SD_Karte randomCard2 = karten[random3];
		Bestellposition<SD_Karte> position2 = new Bestellposition<SD_Karte>(randomCard1,3);
		Bestellposition<SD_Karte> position3 = new Bestellposition<SD_Karte>(randomCard2,4);
		korb.addBestellposition(position3);
		korb.addBestellposition(position2);
		System.out.println("Differenzrechnung:\n" +position2.berechneDifferenz(position3)+ "\n" +position3+ "\n" + position2);
		korb.aktualisiereBestellwert();
		System.out.print("Warenkorb: " + korb);
		
		}
	}

