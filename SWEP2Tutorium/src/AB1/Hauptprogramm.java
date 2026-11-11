package AB1;

public class Hauptprogramm {
	public static void main(String[] args) {
		Meer meer = new Meer(10);
		int i = 0;
		while(i < 10) {
			meer.simuliereTreffenZweierMeerestiere();
			i++;
		}
		meer.ausgeben();
	}

}
