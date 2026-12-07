package AB3;

import swep.InputTools;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;

public class Morse {
	private static String alphabetUndZiffern = "abcdefghijklmnopqrstuvwxyz0123456789";
	private static String[] morseCode = {
	    ".-",    // A
	    "-...",  // B
	    "-.-.",  // C
	    "-..",   // D
	    ".",     // E
	    "..-.",  // F
	    "--.",   // G
	    "....",  // H
	    "..",    // I
	    ".---",  // J
	    "-.-",   // K
	    ".-..",  // L
	    "--",    // M
	    "-.",    // N
	    "---",   // O
	    ".--.",  // P
	    "--.-",  // Q
	    ".-.",   // R
	    "...",   // S
	    "-",     // T
	    "..-",   // U
	    "...-",  // V
	    ".--",   // W
	    "-..-",  // X
	    "-.--",  // Y
	    "--..",  // Z
	    "-----", // 0
	    ".----", // 1
	    "..---", // 2
	    "...--", // 3
	    "....-", // 4
	    ".....", // 5
	    "-....", // 6
	    "--...", // 7
	    "---..", // 8
	    "----."  // 9
	};
	private static HashMap<Character,String> morseCodeTranslate;
	private static HashMap<String,Character> abcTranslate;
	
	private static void initHashMap() {
		morseCodeTranslate = new HashMap<>();
		abcTranslate =  new HashMap<>();
		for(int i = 0; i < alphabetUndZiffern.length(); i++) {
			morseCodeTranslate.put(alphabetUndZiffern.charAt(i), morseCode[i]);
			abcTranslate.put(morseCode[i], alphabetUndZiffern.charAt(i));
		}
	}
	
	public static void main(String[] args) {
	   initHashMap();
	   String text = InputTools.readString("Bitte einen Satz eingeben: ");
	   text = text.replace(",", "").replace(".", "").replace(" ", "").replace("?", "").replace("!", "");
	   File file = new File("morse.txt");
	   try {
		   FileWriter fw = new FileWriter(file);
		   fw.write(toMorse(text));
		   fw.flush();
		   fw.close();
	   }catch(IOException e) {
		   System.out.println("Datei konnte nicht bearbeitet werden.");
	   }
	   
	   try {
		   FileReader fr = new FileReader(file);
		   BufferedReader br = new BufferedReader(fr);
		   String line = br.readLine();
		   System.out.println(toAbc(line));
		   br.close();
	   }catch(IOException e) {
		   System.out.println("Es konnte nicht gelesen werden!");
	   }
	   
	   
	}
	
	
	public static String toMorse(String input) {
		StringBuilder ergebnis = new StringBuilder();
	    input = input.toLowerCase(); // Wichtig, da in wir nur mit Kleinbuchstaben arbeiten wollen!

	    for (int i = 0; i < input.length(); i++) {
	        char zeichen = input.charAt(i);
	        String code = morseCodeTranslate.get(zeichen);

	        if (code != null) {
	            ergebnis.append(code).append(" ");
	        }
	    }

	    return ergebnis.toString();
	}
	
	public static String toAbc(String input) {
		if (input == null) return "";
		
		StringBuilder sb = new StringBuilder();
		String[] teile = input.trim().split(" "); // Aus "... --- ..." wird {"...", "---", "..."}
		
		for (int i = 0; i < teile.length; i++) {
			String code = teile[i];
			Character buchstabe = abcTranslate.get(code);
			if (buchstabe != null) {
				sb.append(buchstabe);
			}
		}
		return sb.toString();
	}

}
