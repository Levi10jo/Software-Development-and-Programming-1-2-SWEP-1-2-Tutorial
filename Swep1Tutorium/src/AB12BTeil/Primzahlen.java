package AB12BTeil;

import java.io.DataOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import swep.InputTools;

public class Primzahlen {
	public static void main(String[] args) { //args = arguments
		if(args.length == 0) {
			System.out.println("Bitte einen Wert über die Kommandozeile übergeben!");
			return;
		}
		System.out.println(args[0]);
		int a = InputTools.readInteger("Bitte eine Zahl eingeben (Anfang des Intervalls): ");
		int b = InputTools.readInteger("Bitte eine Zahl eingeben (Ende des Intervalls): ");
		
//		FileOutputStream fos = new FileOutputStream(args[0]);
//		DataOutputStream dos = new DataOutputStream(fos);
		try {
			DataOutputStream dos = new DataOutputStream(new FileOutputStream(args[0]));
			for(int i = a; i <= b; i++) {
				if(istPrimzahl(i)) { //if(istPrimzahl(i) == true)
					dos.writeInt(i);
				}
			}
			dos.flush();
			dos.close();
		}catch(IOException e) {
			System.out.println("Fehler beim Bearbeiten der Datei!");
		}
		
		
		
		
		
	}
	
	//istprimal([a,b]);
	//Primzahlen haben nur zwei echte Teiler 
	public static boolean istPrimzahl(int n) {
		if(n < 2) {
			return false;
		}
		
		for(int i = 2; i <= Math.sqrt(n); i++) {
			if(n % i == 0) {
				return false;
			}
		}
		
		return true;
		
	
	}

}
