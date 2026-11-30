package AB2;

public class Buch extends Ware{
	private String titel,autor;
	
	public Buch(String t, String a, int p) {
		super(p);
		setTitel(t);
		setAutor(a);
	}

	public String getTitel() {
		return titel;
	}

	public void setTitel(String titel) {
		this.titel = titel;
	}

	public String getAutor() {
		return autor;
	}

	public void setAutor(String autor) {
		this.autor = autor;
	}
	
	public String toString() {
		return "Buch hat folgende Werte:\nTitel: " + titel + "\nAutor: " + autor + super.toString();
	}
	


}
