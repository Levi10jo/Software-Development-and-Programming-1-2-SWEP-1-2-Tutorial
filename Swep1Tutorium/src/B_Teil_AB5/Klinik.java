package B_Teil_AB5;

public class Klinik {
	private String name;
	private Adresse adresse;
	private int anzahlBetten;
	private boolean notaufnahme;
	
	
	public Klinik(String n, Adresse a, int anzB, boolean notA) {
		name = n;
		adresse = a;
		anzahlBetten = anzB;
		notaufnahme = notA;
	}
	
	public Klinik() {
	
	}
	
	
	public String getName() {
		return name;
	}
	
	public Adresse getAdresse() {
		return adresse;
	}
	
	public int getAnzahlBetten() {
		return anzahlBetten;
	}
	
	public boolean getNotaufnahme() {
		return notaufnahme;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	
	public void setAdresse(Adresse a) {
		adresse = a;
	}
	
	public void setAnzahlBetten(int aB) {
		anzahlBetten = aB;
	}
	
	public void setNotaufnahme(boolean n) {
		notaufnahme = n;
	}
	
	public String toString() {
		return "Klinik hat die Eigenschaften: \n" + name + " " + adresse + " " +
				"Anzahl Betten: " + anzahlBetten + ". Hat eine Notaufnahme: " + notaufnahme;
	}
	
	
	

}
