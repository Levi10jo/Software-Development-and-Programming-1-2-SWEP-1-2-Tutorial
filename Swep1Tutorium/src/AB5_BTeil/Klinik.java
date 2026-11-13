package AB5_BTeil;

public class Klinik {
	private String name;
	private Adresse adresse;
	private int anzBetten;
	private boolean notaufnahme;
	
	public Klinik(String n, Adresse adr, int anzBetten, boolean notaufnahme) {
		this.name = n;
		adresse = adr;
		this.anzBetten = anzBetten;
		this.notaufnahme = notaufnahme;
	}
	
	public Klinik() {
		
	}
	
	public boolean getNotaufnahme() {
		return notaufnahme;
	}
	
	public void setNotaufnahme(boolean notaufnahme) {
		this.notaufnahme = notaufnahme;
	}

	public int getAnzBetten() {
		return anzBetten;
	}

	public void setAnzBetten(int anzBetten) {
		this.anzBetten = anzBetten;
	}

	public Adresse getAdresse() {
		return adresse;
	}

	public void setAdresse(Adresse adresse) {
		this.adresse = adresse;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
	
	public String toString() {
		return "Klinik besitzt folgende Eigenschaften:\nName:" + name + "\nAdresse: " + adresse + "\nAnzahl der Betten:" + anzBetten + 
				"\nBesitzt Notaufnahme:" + notaufnahme;  
	}
}
