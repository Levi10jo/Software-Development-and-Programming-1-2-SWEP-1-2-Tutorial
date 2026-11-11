package AB8;

public class Hochschulangehoeriger implements ISortierbar{
	private Adresse wohnort;
	private String hochschule;
	private String name;
	private String vorname;
	
	
	
//
//	@Override
//	public boolean groesser(Object obj) {
//		// TODO Auto-generated method stub
//		return false;
//	}
	
	public boolean groesser(Object obj) {
		return false;
	}

	private boolean gleich(Object obj) {
		return true;
	}

	public int gibBruttoGehalt() {
		return 0;
	}
	
	public String sageEtwas() {
		return "Hallo ich sage etwas Elternklasse";
	}
	
	
	
	

	
	
	
	
	
}
