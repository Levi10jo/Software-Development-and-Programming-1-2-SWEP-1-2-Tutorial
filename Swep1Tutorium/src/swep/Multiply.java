package swep;

public class Multiply {
	public static void main(String[] args) {
		System.out.println("Guten Tag! Hier werden zwei Zahlen multipliziert.");
		int zahl1 = InputTools.readInteger("Bitte Zahl X eingeben: ");
		int zahl2 = InputTools.readInteger("Bitte Zahl X eingeben: ");
		int ergebnis = zahl1 * zahl2;
		System.out.println("Das Ergbenis von " +zahl1+ " * " +zahl2+ " ist " + (zahl1*zahl2));
		System.out.println("Das Ergbenis von " +zahl1+ " * " +zahl2+ " ist " + ergebnis);
	}
}
