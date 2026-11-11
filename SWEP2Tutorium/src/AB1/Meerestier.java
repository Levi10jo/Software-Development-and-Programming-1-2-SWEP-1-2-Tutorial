package AB1;

public abstract class Meerestier {
	private Meerestier[] gefressen = new Meerestier[0];
	
	public abstract boolean frisst(Meerestier mt);
	
	public void friss(Meerestier mt) {
		Meerestier[] tmp = new Meerestier[gefressen.length + 1];
		for(int i = 0; i < gefressen.length; i++) {
			tmp[i] = gefressen[i];
		}
		tmp[gefressen.length] = mt;
		gefressen = tmp;
	}
	
	public void ausgeben(int einrücktiefe) {
		for(int i = 0; i < 4*einrücktiefe; i++) {
			System.out.print(" ");
		}
		System.out.print(this);
		if(gefressen.length > 0) {
			System.out.println(" fraß");
		}else {
			System.out.println();
		}
		for(int i = 0; i < gefressen.length; i++) {
			gefressen[i].ausgeben(einrücktiefe + 1);
		}
	}
	
	
	
	public String toString() {
		return "";
	}
	

}
