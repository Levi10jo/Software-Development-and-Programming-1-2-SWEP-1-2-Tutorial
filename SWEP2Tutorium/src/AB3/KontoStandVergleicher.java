package AB3;

import java.util.Comparator;

public class KontoStandVergleicher implements Comparator<Konto>{

	@Override
	public int compare(Konto o1, Konto o2) {
		return o1.getKontoStand() - o2.getKontoStand();
	}
	
	

}
