package AB9;

public class Hauptprogramm {
	public static void main(String[] args) {
		
		IWert wert1 = new Konto(24);
		IWert wert2 = new Gold(12); //12 Gramm 
		
		int hoeheSaldo = wert1.gibWert();
		int preis = wert2.gibWert();
		
		System.out.println("Höhe des Saldos: " + hoeheSaldo);
		System.out.println("Preis von 12 Gramm Gold: " + preis);
		
		
		
//		Gold gold = new Gold(12);
//		gold.toString();
//		
//		StatischeKlasse.sageEtwas();
//		
//		StatischeKlasse sk = new StatischeKlasse();
//		sk.sageWiederEtwas();
	}

}
