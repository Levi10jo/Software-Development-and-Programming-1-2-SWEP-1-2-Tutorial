package AB5_BTeil;

import swep.InputTools;

public class Klinikverwaltung {
	public static void main(String[] args) {
		Adresse adr;
		adr = new Adresse(); //leere Klammern wegen des leeren Konstruktors
		adr.setPlz("87439");
		adr.setOrt("Kempten");
		adr.setStrasse("Robert-Weixler-Straße");
		adr.setHausnummer("50");
		
		Klinik k;
		k = new Klinik(); //leere Klammern wegen des leeren Konstruktors
		k.setName("Klinikum Kempten");
		k.setAnzBetten(510);
		k.setNotaufnahme(true);
		k.setAdresse(adr);
		System.out.println(k);
		
		/*warum kann man direkt auf die readString Methode zugreifen? Warum brauchen wir nicht InputTools it = new InputTools(); it.readString?
		Weil die Methode readString (so auch die anderen read Methoden) das Stichwort static haben (siehe Code InputTools!)
		Die Klasse InputTools müsst ihr für die Klausur NICHT zu 100% verstehen, es reicht nur zu wissen, dass die Methoden static sind
		und dass man einen Übergabeparameter vom Typ String braucht (hier also "Bitte gebe eine Straße ein: ")*/
		String straße = InputTools.readString("Bitte gebe eine Straße ein: ");
		String hausnummer = InputTools.readString("Bitte gebe eine Hausnummer ein: ");
		String ort = InputTools.readString("Bitte gebe einen Ort ein: ");
		String plz = InputTools.readString("Bitte gebe eine PLZ ein: ");
		
		Adresse adr2;
		adr2 = new Adresse(straße, hausnummer, plz, ort);
		
		String klinikName = InputTools.readString("Bitte einen Namen für das Klinikum eingeben: ");
		int anzBetten = InputTools.readInteger("Bitte Anzahl der Betten eingeben: ");
		//blöd, eine readBoolean Methode gibt es nicht... wir brauchen einen anderen Weg
		int notaufnahmeVorhanden = InputTools.readInteger("Bitte gebe eine Zahl ein (0 = true ; alles andere = false): ");
		//das hier ist der andere Weg!
		boolean notaufnahme;
		if(notaufnahmeVorhanden == 0) {
			notaufnahme = true;
		}else{
			notaufnahme = false;
		}
		/*in dieser if Abfrage wandeln wir also den int Wert von notaufnahmeVorhanden in einen boolean um und speichern diesen
		in der Variable notaufnahme*/
		
		Klinik klinik;
		klinik = new Klinik(klinikName, adr2, anzBetten, notaufnahme);
		System.out.println(klinik);
	}

}
