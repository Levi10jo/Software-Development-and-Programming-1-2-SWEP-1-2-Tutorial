package swepB;

public class Mitglied {
	private Addresse addresse;
	private String name;
	private String vorname;
	private String mitgliedsnummer;
	
	
	public Mitglied() {
		
	}
	
	public Mitglied(Addresse a, String n, String v, String h) {
		addresse = a;
		name = n;
		vorname = v;
		mitgliedsnummer = h;
	}
	
	
	
	public Addresse getAddresse() {
		return addresse;
	}
	
	public void setAddresse(Addresse a) {
		this.addresse = a;
	}
	
	public String getName() {
		return name;
	}
	
	public void setName(String n) {
		name = n;
	}
	
	public String getVorname() {
		return vorname;
	}
	
	public void setVorname(String v) {
		this.vorname = v;
	}
	
	public String getMitgliedsnummer() {
		return mitgliedsnummer;
	}
	
	public void setMitgliedsnummer(String m) {
		mitgliedsnummer = m;
	}
	
	public String toString() {
		return "Das Mitglied mit folgenden Werten: " + getName() + " " + getVorname() 
		+ ", " + getAddresse() + ", ID: " + getMitgliedsnummer(); 
				
	}
	
	
	
	

}
