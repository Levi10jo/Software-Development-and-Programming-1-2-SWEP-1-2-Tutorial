package AB12_BTeil;

import java.io.DataInputStream;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;

public class PAusgabe {
	public static void main(String[] args) {
		if(args.length != 1) {
			System.out.print("Fehler, es wurde nicht eingegeben über die Kommandozeile!");
			return;
		}
//		int a = 2;
//		char b = '2';
		try {
			DataInputStream dis = new DataInputStream(new FileInputStream(args[0]));
			int zaehler = 0;
			while(true) {
				try {
					int zahl = dis.readInt();
					zaehler++;
					System.out.printf("%10d", zahl);
					if(zaehler % 3 == 0) {
						System.out.println();
					}
				}catch(EOFException eof) {
					break;
				}
			}
			dis.close();
		}catch(IOException e) {
			System.out.println("Fehler beim Bearbeiten der Datei!");
		}
	}
}
