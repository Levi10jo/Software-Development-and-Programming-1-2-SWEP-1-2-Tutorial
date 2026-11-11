package AB12_BTeil;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

import swep.InputTools;

public class ZufallsZahlenErstellen {
	public static void main(String[] args) {
		int n = InputTools.readInteger("Wie viele Zufallszahlen sollen erstellt werden?");
		int zz = 1;
		try {
			BufferedWriter bw = new BufferedWriter(new FileWriter("zahlen.txt"));
			for(int i = 0; i < n; i++) {
				zz = (int) (Math.random() * 100 + 1);
				bw.write(Integer.toString(zz));
				bw.newLine();
			}
			bw.flush();
			bw.close();
		}catch(IOException e) {
			System.out.println("Fehler: " + e.getMessage());
		}
	}

}
