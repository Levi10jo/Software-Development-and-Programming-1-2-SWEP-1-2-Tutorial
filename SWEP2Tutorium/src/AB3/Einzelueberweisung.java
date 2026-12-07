package AB3;


public class Einzelueberweisung extends Ueberweisung{
	private int betrag;
	private Konto anKonto;
	private Konto perKonto;
	
	public Einzelueberweisung(Konto anKonto, Konto perKonto, int betrag) {
		this.anKonto = anKonto;
		this.perKonto = perKonto;
		this.betrag = betrag;
	}
	
	public void buchen() {
		anKonto.setKontoStand(anKonto.getKontoStand() + betrag);
		perKonto.setKontoStand(perKonto.getKontoStand() - betrag);
	}

}
