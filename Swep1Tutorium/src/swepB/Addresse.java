package swepB;

public class Addresse {
	private String strasse;
	private String hausnummer;
	private String plz;
	private String ort;
	
//	double zahl1 = 1.99;
//	int zahl2 = 2;
	
	// ort: String
	
	public Addresse(String s, String h, String plz, String ort) {
		strasse = s;
		hausnummer = h;
		this.plz = plz;
		this.ort = ort;
	}
	
	public Addresse() {  //leerer Konstruktor 
		
	}
	
	//Addresse adresse = new Addresse("Teststrasse", "14", ....)
	//Addresse adresse = new Addresse();
	
	public String getStrasse() {
		return strasse;
	}
	
	public void setStrasse(String strasse) {
		this.strasse = strasse;
	}
	
	public String getHausnummer() {
		return hausnummer;
	}
	
	public void setHausnummer(String h) {
		hausnummer = h;
	}
	
	public String getPlz() {
		return plz;
	}
	
	public void setPlz(String plz) {
		this.plz = plz;
	}
	
	public String getOrt() {
		return ort;
	}
	
	public void setOrt(String o) {
		ort = o;
	}
	
	public String toString() {
		return " " + getStrasse() + " " + getHausnummer() 
		+ ", " + getPlz() + " " + getOrt(); 
	}
	
	
	
	

}
