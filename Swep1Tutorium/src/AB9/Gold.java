package AB9;

public class Gold implements IWert{
	
	private int menge;
	
	
	
	
	public Gold(int menge) {
		this.menge = menge;
	}

	@Override
	public int gibWert() {
		// TODO Auto-generated method stub
		int zufallsZahl = (int)(Math.random() * 46) + 30;
		//int zz = (int) (Math.random()); //(0.0 inklusive aber 1.0 exklusive)
		return menge * zufallsZahl;
	}
	
	public String toString() {
		return "Gold mit den Eigenschaften:\n" + "Menge: " + menge;
	}
	

}
