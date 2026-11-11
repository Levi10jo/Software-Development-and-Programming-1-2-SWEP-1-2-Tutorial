package AB12_BTeil;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

//Wichtig: DataOutputStream dos = new DataOutputsStream(new FileOutputStream("name.txt"));
//try catch Block mit der passenden Exception (IOException e)
//dos.writeInt(2);

import swep.InputTools;

public class Primzahlen {
	public static void main(String[] args) {
		
		if(args.length == 0) {
			System.out.print("Fehler, es wurde nicht eingegeben über die Kommandozeile!");
			return;
		}
		int a = InputTools.readInteger("Bitte einen positiven Wert eingeben (Beginn des Intervalls)");
		int b = InputTools.readInteger("Bitte einen positiven Wert eingeben (Grenze des Intervalls");
		
		try {
			DataOutputStream dos = new DataOutputStream(new FileOutputStream(args[0]));
			//DataOutputStream abc = new DataOutputStream(new FileOutputStream("primzahlendatei"));
			for(int i = a; i <= b; i++) {
				if(primzahl(i)) {
					dos.writeInt(i);
				}
			}
			dos.flush();
			dos.close();
		}catch(IOException e) {
			//e.getMessage();
			System.out.println("Fehler beim Bearbeiten der Datei");
		}
		
		
		
	}
	
	public static boolean primzahl(int n) {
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
