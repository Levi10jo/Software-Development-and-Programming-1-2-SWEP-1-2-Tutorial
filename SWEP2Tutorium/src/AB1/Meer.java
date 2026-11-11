package AB1;

public class Meer {
	private final static int ANZ_MEERESTIER_ARTEN = 4;
	private int anzIndividuen;
	private Meerestier[] meerestiere;
	
	public Meer(int anzIndividuen) {
		this.anzIndividuen = anzIndividuen;
		meerestiere = new Meerestier[anzIndividuen];
		for(int i = 0; i < anzIndividuen; i++) {
			int random = (int) (Math.random() * ANZ_MEERESTIER_ARTEN); //random Zahl zwischen 0 und 3
			switch(random) {
			case 0:
				meerestiere[i] = new Hai(); //Polymorphismus
				break;
			case 1:
				meerestiere[i] = new Makrele(); //Polymorphismus
				break;
			case 2:
				meerestiere[i] = new Muschel(); //Polymorphismus
				break;
			case 3:
				meerestiere[i] = new Robbe(); //Polymorphismus
				break;
			}
		}
	}
	
	
	private void gefressen(int idx) {
		Meerestier[] tmp = new Meerestier[meerestiere.length - 1];
		for(int i = 0; i < idx; i++) {
			tmp[i] = meerestiere[i]; 
		}
		for(int i = idx; i < tmp.length; i++) {
			tmp[i] = meerestiere[i+1];
		}
		meerestiere = tmp;
		anzIndividuen--;
	}
	
	
	public void simuliereTreffenZweierMeerestiere() {
		int random1 = (int) (Math.random() * meerestiere.length);
		int random2;
		do {
			random2 = (int) (Math.random() * meerestiere.length);
		}while (random1 == random2);
		if(meerestiere[random1].frisst(meerestiere[random2])) {
			meerestiere[random1].friss(meerestiere[random2]);
			gefressen(random2);
		}else if(meerestiere[random2].frisst(meerestiere[random1])) {
			meerestiere[random2].friss(meerestiere[random1]);
			gefressen(random1);
		}
	}
	
	public void ausgeben() {
		System.out.println("Meer enthält " +anzIndividuen+ " Individuen\n");
		for(int i = 0; i < anzIndividuen; i++) {
			meerestiere[i].ausgeben(1);
		}
	}
}
