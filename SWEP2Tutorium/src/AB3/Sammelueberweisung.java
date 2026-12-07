package AB3;


public class Sammelueberweisung extends Ueberweisung{
	private final static int MAX_UEBERWEISUNGEN = 10;
	private Ueberweisung[] ueberweisungen;
	
	public Sammelueberweisung() {
		ueberweisungen = new Ueberweisung[0];
	}
	
	public boolean hinzufuegen(Ueberweisung u) {
		if(ueberweisungen.length < MAX_UEBERWEISUNGEN) {
			Ueberweisung[] tmp = new Ueberweisung[ueberweisungen.length + 1];
			for(int i = 0; i < ueberweisungen.length; i++) {
				tmp[i] = ueberweisungen[i];
			}
			tmp[tmp.length-1] = u;
			ueberweisungen = tmp;
			return true;
		}
		return false;
	}
	
	public void buchen() {
		for(Ueberweisung u : ueberweisungen) {
			u.buchen();
		}
	}

}
