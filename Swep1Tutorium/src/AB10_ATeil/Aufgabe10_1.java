package AB10_ATeil;

public class Aufgabe10_1 {
	public static void main(String[] args) {
		System.out.println(iterativeMethode(20));
		System.out.println(rekursiveMethode(20));
		System.out.println(iterativeMethode2(19));
		System.out.println(rekursiveMethode2(19));
		
	}
	
	public static int iterativeMethode(int n) {
		int hilfsvariable = 0;
		for(int i = 3; i <= n; i++) {
			hilfsvariable += (i*i*i) - (i*i) + i;
		}
		
		return hilfsvariable;
		
	}
	
	public static int rekursiveMethode(int n) {
		int hilfsvariable;
		if(n < 3) {
			return 0; 
		}
		
		hilfsvariable = ((n*n*n) - (n*n) + n) + rekursiveMethode(n-1);
		return hilfsvariable;
	}
	
	public static int iterativeMethode2(int n) {
		int hilfsvariable = 1;
		for(int i = 1; i <= n; i++) {
			hilfsvariable *= (i/i+1);
		}
		return hilfsvariable;
	}
	
	public static int rekursiveMethode2(int n) {
		int hilfsvariable;
		if(n < 1) {
			return 1;
		}
		
		hilfsvariable = (n/n+1) * rekursiveMethode2(n-1);
		return hilfsvariable;
	}

}
