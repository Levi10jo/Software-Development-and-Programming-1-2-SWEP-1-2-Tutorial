package AB12BTeil;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class ZufallsZahlenAuslesen {
	public static void main(String[] args){
		int anzahl = 0;
		double durchschnitt;
		int summe = 0;
		try {
			BufferedReader br = new BufferedReader(new FileReader("zahlen.txt"));
			String line;
			while((line = br.readLine()) != null) {
				anzahl++;
				summe += Integer.parseInt(line);
				System.out.println("Anzahl ist: " + anzahl);
				System.out.println("Summe ist: " + summe);
			}
			durchschnitt = summe/anzahl;
			System.out.println("Durchschnitt ist: " + durchschnitt);
			br.close();
		}catch(IOException e) {
			System.out.println("Fehler beim Bearbeiten der Datei!");
		}
	}

}
