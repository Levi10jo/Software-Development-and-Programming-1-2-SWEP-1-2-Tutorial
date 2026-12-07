package AB8_ATeil;

import swep.InputTools;
//wie immer gilt: Code könnte man schöner schreiben, aber für SWEP1 Verhältnisse ist das natürlich völlig in Ordnung :)
public class Berechnungen {
	public static void main(String[] args) {
		int zahl1 = 0;
		int zahl2 = 0;
		System.out.println("Kleiner Rechner");
		while(true) {
			System.out.println("Aktuelle Operanden: " + zahl1 + " und " + zahl2);
			String eingabe = InputTools.readString("Operatoren (+-*/&|^), Operanden (1, 2) oder Ende (0)? ");
			/*Switch benutzen um mehrere cases zu verwenden bessere schreibweise als mehrere ifs zu verwenden
			nach jedem case folgt immer ein break!
			Mehtode charAt() ist für Swep1 etwas komplex, wird in der Klausur nicht drankommen
			Ihr müsste einfach wissen, dass diese Methode den Wert der Variablen eingabe rausholt
			in einer switch also in den runden Klammern steht die Variable bzw. der Wert drinnen, der "beobachtet" wird*/
			switch(eingabe.charAt(0)) {
			case '1':  zahl1 = readOperand(1); break; //ein case repräsentiert eine if Abfrage
			case '2':  zahl2 = readOperand(2); break;
			case '0': return;
			case '+': printOutput(zahl1,zahl2,'+',zahl1+zahl2); break;
			case '-': printOutput(zahl1,zahl2,'-',zahl1-zahl2); break;
			case '*': printOutput(zahl1,zahl2,'*',zahl1*zahl2); break;
			case '/': printOutput(zahl1,zahl2,'/',zahl1/zahl2); break;
			case '&': printOutput(zahl1,zahl2,'&',zahl1&zahl2); break;
			case '|': printOutput(zahl1,zahl2,'|',zahl1|zahl2); break;
			case '^': printOutput(zahl1,zahl2,'^',zahl1^zahl2); break;
			default: System.out.println("Ungültiges Zeichen!!"); //default ist zu vergleichen wie else in einer if Abfrage
			}
		}
	}
	
	static int readOperand(int opNr) { //Berechnungen b = new Berechnungen(); ohne static ;  Berechnungen.readOperand(); mit static deswegen keine Sichtbarkeit nötig
		int rueckgabe = InputTools.readInteger("Zahl " + opNr +  ":");
		return rueckgabe;
	}
	
	static void printOutput(int op1, int op2, char op, int res) {
		System.out.println(op1 + " " + op + " " + op2 + " " + "= " + res);
	}


}
