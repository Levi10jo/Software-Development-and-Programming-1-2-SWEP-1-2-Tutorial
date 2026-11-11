package AB1_BTeil;

public class Verwaltung {
	public static void main(String[] args) {
		int zahl1;
		String alter;
		Mitarbeiter m;
		m = new Mitarbeiter();
		//Mitarbeiter m = new Mitarbeiter();
		m.setName("Mustermann");
		m.setVorname("Max");
		m.setPersonalnummer(12323);
		System.out.println(m);
	}

}
