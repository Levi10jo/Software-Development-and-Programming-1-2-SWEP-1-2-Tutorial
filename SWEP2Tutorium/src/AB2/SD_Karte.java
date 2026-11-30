package AB2;

public class SD_Karte extends Ware{
	private String nameHersteller;
	private int kapazitaetGB;
	
	public SD_Karte(String nH, int kGB, int p) {
		super(p);
		setNameHersteller(nH);
		setKapazitaetGB(kGB);
	}

	public String getNameHersteller() {
		return nameHersteller;
	}

	public void setNameHersteller(String nameHersteller) {
		this.nameHersteller = nameHersteller;
	}

	public int getKapazitaetGB() {
		return kapazitaetGB;
	}

	public void setKapazitaetGB(int kapazitaetGB) {
		this.kapazitaetGB = kapazitaetGB;
	}
	
	public String toString() {
		return "SD-Karte mit folgenden Werten:\nName des Herstellers: " +nameHersteller+ "\nKapazität in GB: " +kapazitaetGB+ super.toString();
	}

}
