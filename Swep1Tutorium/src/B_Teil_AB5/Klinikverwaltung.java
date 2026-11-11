package B_Teil_AB5;

import swep.InputTools;

public class Klinikverwaltung {
	public static void main(String[] args) {
		Adresse adr;
		adr = new Adresse();
		adr.setPlz("87439");
		adr.setOrt("Kempten");
		adr.setStrasse("Robert-Weixler-Straße");
		adr.setHausnummer("50");
		
		Klinik k;
		k = new Klinik();
		k.setName("Klinikum Kempten");
		k.setAnzahlBetten(510);
		k.setNotaufnahme(true);
		k.setAdresse(adr);
		
		System.out.println(k);
		
		String eingabeStrasse = InputTools.readString("Bitte Strasse eingeben: ");
		String eingabeHausnummer = InputTools.readString("Bitte Hausnummer eingeben: ");
		String eingabePLZ = InputTools.readString("Bitte PLZ eingeben: ");
		String eingabeOrt = InputTools.readString("Bitte Ort eingeben ");
		
		Adresse adr2;
		adr2 = new Adresse(eingabeStrasse, eingabeHausnummer, eingabePLZ, eingabeOrt);
		
		String eingabeName = InputTools.readString("Bitte Name des Klinikums eingeben: ");
		int eingabeBettenAnzahl = InputTools.readInteger("Bitte Bettenanzahl eingeben: ");
		int eingabeNotaufnahme = InputTools.readInteger("Ist eine Notaufnahme da?: 1 = Ja ; alles andere = Nein");
		
		if(eingabeNotaufnahme == 1) {
			k.setNotaufnahme(true);
		}else {
			k.setNotaufnahme(false);
		}
		//optional könnte man noch testen, ob überhaupt eine Zahl eingegeben wurde
		
		Klinik klinik = new Klinik(eingabeName, adr2, eingabeBettenAnzahl, k.getNotaufnahme());
		
		System.out.println(klinik);
		
		
	}

}
