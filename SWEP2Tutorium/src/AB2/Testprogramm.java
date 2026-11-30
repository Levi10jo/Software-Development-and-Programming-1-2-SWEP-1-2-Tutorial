package AB2;

public class Testprogramm {
	public static void main(String[] args) {
		IFlaecheninhalt[] objects = {new Dreieck<Integer>(3,4), new Dreieck<Double>(3.0,4.0), new Kreis<Integer>(5), new Kreis<Double>(5.0),
		                             new Rechteck<Integer>(3,4), new Rechteck<Double>(3.0,4.0), new Quadrat<Integer>(4), new Quadrat<Double>(4.0)};
		
		for(IFlaecheninhalt i : objects) {
			System.out.println(i.gibFlaecheninhalt());
		}
	}

}
