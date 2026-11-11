package B_Teil_AB7;

import swep.InputTools;

public class Testprogramm{
	public static void main(String[] args) {
		int tag  = InputTools.readInteger("Bitte einen Tag eingeben");
		int monat = InputTools.readInteger("Bitte einen Monat eingeben");
		int jahr = InputTools.readInteger("Bitte ein Jahr eingeben");
		Person p1 = new Person("Mustermann", "Max", 26, 11, 2002);
		int alter = p1.alter(tag, monat, jahr);
		System.out.println("Die Person ist " + alter + " Jahre alt");
		System.out.print(p1);
		
		
	}

}
