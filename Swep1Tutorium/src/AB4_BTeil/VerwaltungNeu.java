package AB4_BTeil;

public class VerwaltungNeu {
	public void main(String[] args) {
		Adresse a;
		a = new Adresse();
		a.setStrasse("Beispielstrasse");
		a.setHausnummer("12");
		a.setPlz("87600");
		a.setOrt("Kaufbeuren");
		
		Mitglied m;
		m = new Mitglied();
		m.setName("Mustermann");
		m.setVorname("Max");
		m.setAdresse(a);
		m.setMitgliedsnummer("082454");
		System.out.println(m);
		
		//Hier sieht man den Sinn zwischen dem leeren (oben) und vollständigen (unten) Konstruktor
		
		Adresse b = new Adresse("BeispielstrasseZwei", "21", "87777", "Beispielort"); //Reihenfolge spielt eine Rolle!
		Mitglied m2 = new Mitglied("Musterfrau", "Melanie", b, "3425");
		System.out.println(m2);
		
	}

}
