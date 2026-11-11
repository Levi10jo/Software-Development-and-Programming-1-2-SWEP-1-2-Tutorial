package AB12_BTeil;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class ZufallsZahlenAuslesen {
	public static void main(String[] args) {
		int anzahl = 0;
		int summe = 0;
		int zz = 0;
		int durchschnitt = 0;
		
		try {
			BufferedReader br = new BufferedReader(new FileReader("zahlen.txt"));
			String line;
			while((line = br.readLine()) != null) {
				zz = Integer.parseInt(line);
				anzahl++;
				System.out.println("Zufallszahl lautet: " + zz);
				summe += zz;
			}
			br.close();
			durchschnitt = summe / anzahl;
			System.out.println("Anzahl der Zufallszahlen: " + zz);
			System.out.println("Durchschnitt: " + durchschnitt);
		}catch(IOException e) {
			System.out.println("Fehler beim Bearbeiten der Datei");
			
		}
	}

}
