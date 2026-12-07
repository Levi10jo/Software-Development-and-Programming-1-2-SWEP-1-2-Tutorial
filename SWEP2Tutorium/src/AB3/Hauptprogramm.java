package AB3;

import java.util.Arrays;

public class Hauptprogramm {
	public static void main(String[] args) {
		Konto[] konten = new Konto[3];
		konten[0] = new Konto("11234123",1123000);
		konten[1] = new Konto("223123",2213000);
		konten[2] = new Konto("3312312",3000);
		System.out.println("--------Ausgabe des unsortierten Arrays--------");
		for(Konto k : konten) {
			System.out.println(k);
		}
		Arrays.sort(konten);
		System.out.println("--------Ausgabe des sortierten Arrays--------");
		for(Konto k : konten) {
			System.out.println(k);
		}
		konten[0].setKontoStand(1112300);
		konten[1].setKontoStand(2123200);
		konten[2].setKontoStand(3123300);
		Arrays.sort(konten);
		System.out.println("--------Ausgabe des sortierten Arrays NACH neuem Setzen der Kontostände--------");
		for(Konto k : konten) {
			System.out.println(k);
		}
		
	}

}
