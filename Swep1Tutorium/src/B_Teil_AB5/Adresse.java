package B_Teil_AB5;

public class Adresse {
	private String strasse;
	private String hausnummer;
	private String plz;
	private String ort;
	
	
	public Adresse(String s, String h, String plz, String ort) {
		strasse = s;
		hausnummer = h;
		this.plz = plz;
		this.ort = ort;
	}
	
	public Adresse() {  //leerer Konstruktor 
		
	}
	
	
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
