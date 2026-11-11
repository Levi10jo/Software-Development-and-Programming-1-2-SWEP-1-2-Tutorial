package AB9;

import swep.InputTools;

public class Wochentag_Bestimmung {
	public static void main(String[] args) {
		
		
		int tag = InputTools.readInteger("Bitte Tag eingeben: ");
		int monat = InputTools.readInteger("Bitte einen Monat eingeben (als Zahl): ");
		int jahr = InputTools.readInteger("Bitte ein Jahr eingeben: ");
		
		int startwert;
		int schaltTag;
		startwert = (jahr - 1900) * 365 + tag;
		schaltTag = startwert + (jahr - 1900) / 4;
		
		if((jahr % 4 == 0) && (monat == 1 || monat == 2)){
			//startwert = startwert - 1;
			startwert--;
			//startwert -= -1;
		}
		
		int[] months = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31};
		
		for(int i = 0; i < monat - 1 ; i++) {
			schaltTag += months[i];
		}
		
		int wochentag = schaltTag % 7;
		
		String[] wochentage = {"Sonntag" , "Monatg", "Dienstag", "Mittwoch", "Donnerstag", "Freitag", "Samstag"};
		
		System.out.println("Wochentag: " + wochentage[wochentag]);
	}
}
