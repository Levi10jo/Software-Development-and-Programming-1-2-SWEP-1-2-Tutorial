package AB1_BTeil;

public class Mitarbeiter {
	
	private String name;
	private String vorname;
	private int personalnummer;
	//public int alter;
	
	public int getPersonalnummer() {
		return personalnummer;
	}
	
	public void setPersonalnummer(int pn) {
		this.personalnummer = pn;
		//2 Möglichkeit personalnummer = pn;
	}
	
	public String getName() {
		return name;
	}
	
	public void setName(String n) {
		name = n;
	}
	
	public String getVorname() {
		return this.vorname;
	}
	
	public void setVorname(String vorname) {
		this.vorname = vorname;
	}
	
	
	public String toString() {
		return "Mitarbeiter hat folgende Werte:\nName: " + this.name + "\nVorname: " + this.vorname + "\nPersonalnummer: " + personalnummer;
	}
	
	
	
	
	

}
