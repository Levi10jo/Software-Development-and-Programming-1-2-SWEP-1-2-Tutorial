package AB2;

public class Hauptprogramm {
	public static void main(String[] args) {
		Konto k1 = new Konto("1234",300);
		Konto k2 = new Konto("5678", 500);
		Konto k3 = new Konto("3454", 1000);
		Konto k4 = new Konto("3123", 5000);
		Sammelueberweisung s = new Sammelueberweisung();
		s.hinzufuegen(new Einzelueberweisung(k1,k2,200));
		s.hinzufuegen(new Einzelueberweisung(k3,k4,500));
		Sammelueberweisung s2 = new Sammelueberweisung();
		s2.hinzufuegen(new Einzelueberweisung(k1,k3,50));
		s2.hinzufuegen(new Einzelueberweisung(k2,k4,300));
		s.hinzufuegen(s2);
		s.buchen();
		System.out.println(k1);
		System.out.println(k2);
		System.out.println(k3);
		System.out.println(k4);
	}
	

}
