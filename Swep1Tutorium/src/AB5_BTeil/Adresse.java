package AB5_BTeil;

public class Adresse {
	private String strasse;
	private String hausnummer;
	private String plz;
	private String ort;
	
	
	
	public Adresse() { //fertig, leerer Konstruktor; Adresse a = new Adresse(); a.setStrasse = "Beispielstraße";
		
	}
	
	public Adresse(String s, String hausnummer, String plz, String o) { //wie setter, Adresse adresse = new Adresse("Beispielstraße", "234", "87600", Kempten")
		strasse = s;
		this.hausnummer = hausnummer;
		this.plz = plz;
		ort = o;
	}
	
	public String getStrasse() {
		return strasse; //return this.strasse
	}
	
	public String getHausnummer() {
		return hausnummer; //return this.
	}
	
	public String getPlz() {
		return plz; //return this.
	}
	
	public String getOrt() {
		return ort; //return this.
	}
	
	public void setStrasse(String strasse) {
		this.strasse = strasse;
	}
	
	public void setHausnummer(String h) {
		hausnummer = h;
	}
	
	public void setPlz(String p) {
		plz = p;
	}
	
	public void setOrt(String ort) {
		this.ort = ort;
	}
	
	public String toString() {
		return "Adresse mit den folgenden Werten:\nStrasse:" +strasse+ "\nHausnummer:" +this.hausnummer+ "\nPLZ:" +plz  + "\nOrt:"          + ort;
	}

}
