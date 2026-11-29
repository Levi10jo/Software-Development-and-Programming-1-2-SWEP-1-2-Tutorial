package AB7_ATeil;

public class Aufgabe_P2 {
	public static void main(String[] args) {
		System.out.println("a | b | c | r");
		System.out.println("---+---+---+---");
		for(int i = 0; i < 2; i++) {
			for(int j = 0; j < 2; j++) {
				for(int k = 0; k < 2; k++) {
					System.out.print(" " + i + " | " + j + " | " + k + " | ");
					boolean a,b,c;
					a = i != 0;
					b = j != 0;
					c = k != 0;
					//Ternärer Operator
					/*int x = 2;
					System.out.println(x == 2 ? "gerade" : "ungerade");
					if(x == 2) {
						System.out.println("gerade");
					}else {
						System.out.println("ungerade");
					}*/
				
					if((a == true && (b == true && c == true)) || (a == true && (b == false && c == false))) {
						System.out.println("1");
					}else if((a == false && b != c)) {
						System.out.println("1");
					}else {
						System.out.println("0");
					}
					//kann man auch schöner schreiben: System.out.println((a && b == c) || (!a && b != c) ? "1" : "0");
				}
			}
		}
	}

}
