package AB4_BTeil;

public class Mitglied {
	private String name;
	private String vorname;
	private Adresse adresse;
	private String mitgliedsnummer;
	
	public Mitglied() {
		
	}
	
	public Mitglied(String name, String v, Adresse a, String mitgliedsnummer) {
		this.setName(name);
		setVorname(v);
		setAdresse(a);
		this.setMitgliedsnummer(mitgliedsnummer);
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getVorname() {
		return vorname;
	}

	public void setVorname(String vorname) {
		this.vorname = vorname;
	}

	public Adresse getAdresse() {
		return adresse;
	}

	public void setAdresse(Adresse adresse) {
		this.adresse = adresse;
	}

	public String getMitgliedsnummer() {
		return mitgliedsnummer;
	}

	public void setMitgliedsnummer(String mitgliedsnummer) {
		this.mitgliedsnummer = mitgliedsnummer;
	}
	
	
	
	public String toString() {
		return "Mitglied hat die folgenden Werte:\nName:" + this.name + "\nVorname:" + vorname + "\nAdresse:" + adresse + "\nMitgliedsnummer:" + this.mitgliedsnummer;
 	}
	

}
