package AB12BTeil;

import java.io.DataInputStream;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class PAusgabe {
	public static void main(String[] args){
		if(args.length == 0) {
			return;
		}
		int counter = 0;
		try {
			DataInputStream dis = new DataInputStream(new FileInputStream(args[0]));
			while(true) {
				try {
					int i = dis.readInt();
					counter++;
					System.out.printf("%10d", i);  //System.out.println("Zahl ist: " + i);
					if(counter % 3 == 0) {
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
