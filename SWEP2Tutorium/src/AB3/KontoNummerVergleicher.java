package AB3;

import java.util.Comparator;

public class KontoNummerVergleicher implements Comparator<Konto>{

	@Override
	public int compare(Konto o1, Konto o2) {
		int nr1 = Integer.parseInt(o1.getKontoNummer());
		int nr2 = Integer.parseInt(o2.getKontoNummer());
		return nr1 - nr2;
	}
	
	

}
