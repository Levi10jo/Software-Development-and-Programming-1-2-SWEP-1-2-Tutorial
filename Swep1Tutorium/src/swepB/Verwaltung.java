package swepB;



public class Verwaltung {
	
	
	public static void main(String[] args) {
		Addresse a;
		a = new Addresse();
		a.setHausnummer("14");
		a.setOrt("Kempten");
		a.setPlz("4554");
		a.setStrasse("Teststrasse");
		
		Mitglied m;
		m = new Mitglied();
		m.setAddresse(a);
		m.setMitgliedsnummer("12");
		m.setName("Yalcin");
		m.setVorname("Levent");
		
		System.out.println(m);
		
		Addresse b;
		b = new Addresse("Teststrasse2", "14", "87600", "Kaufbeuren");
		
		Mitglied m2;
		m2 = new Mitglied(b, "Max", "Mustermann", "123");
		
		System.out.println(m2);
		
		
		
		
		
	}

}
