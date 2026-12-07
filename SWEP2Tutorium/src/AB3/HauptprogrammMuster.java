package AB3;

import java.util.Arrays;

public class HauptprogrammMuster {
	public static void main(String[] args) {
		Konto[] konten = new Konto[3];
		konten[0] = new Konto("11234123",1123000);
		konten[1] = new Konto("223123",2213000);
		konten[2] = new Konto("3312312",3000);
		System.out.println("--------Ausgabe des unsortierten Arrays--------");
		for(Konto k : konten) {
			System.out.println(k);
		}
		Arrays.sort(konten, new KontoStandVergleicher());
		System.out.println("--------Ausgabe des Arrays (nach der Regel: Kontostand)--------");
		for(Konto k : konten) {
			System.out.println(k);
		}
		Arrays.sort(konten, new KontoNummerVergleicher());
		System.out.println("--------Ausgabe des Arrays (nach der Regel: Kontonummer)--------");
		for(Konto k : konten) {
			System.out.println(k);
		}
		//Strategie-Muster wird hier verwendet!

	}

}
