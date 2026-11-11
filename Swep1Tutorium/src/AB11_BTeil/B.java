package AB11_BTeil;

public class B {
	private int randomInt;
	
	
	public B() {
		randomInt = (int) (Math.random() * 100);
	}
	
	
	public int getRandomInt() {
		return randomInt;
	}
	
	public String toString() {
		return "B hat den Wert: " + randomInt;
	}

}
