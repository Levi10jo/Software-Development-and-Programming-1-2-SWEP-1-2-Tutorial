package AB7_ATeil;
import swep.InputTools;

public class Aufgabe_P1 {
	public static void main(String[] args) {
		int[] array = new int[3]; //Möglichkeit 1 ein Array zu definieren
		//int[] array2 = {12,23,33,44}; Möglichkeit 2
		//int[] array3;
		//array3 = new int[3]; Möglichkeit 1 aber getrennt	
		for(int i = 0; i < 3; i++) {
			int var = InputTools.readInteger("Bitte ein Ganzzahl eingeben: ");
			array[i] = var;
		}
		/*kann man auch schöner schreiben:
	    Beispiel: boolean a = array[0] != 0;*/
		boolean a,b,c;
		if(array[0] != 0){
			a = true;
		}else {
			a = false;
		}
		if(array[1] != 0) {
			b = true;
		}else {
			b = false;
		}
		if(array[2] != 0) {
			c = true;
		}else {
			c = false;
		}
		//kann man auch schöner schreiben, wenn man das Muster erkennt: if((a && b == c) || (!a && b != c))
		if((a == true && (b == true && c == true)) || (a == true && (b == false && c == false))) {
			System.out.println("1");
		}else if((a == false && b != c)) {
			System.out.println("1");
		}else {
			System.out.println("0");
		}
		
	}

}
