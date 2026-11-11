package AB12BTeil;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

import swep.InputTools;

public class ZufallsZahlenEinlesen {
	public static void main(String[] args) {
//		int a = 10;
//		String a2 = "10";
//		System.out.println(a);
//		System.out.println(a2);
		
		int n = InputTools.readInteger("Wie viele Zufallszahlen sollen erstellt werden?");
		try {
			BufferedWriter bw = new BufferedWriter(new FileWriter("zahlen.txt"));
			for(int i = 1; i <= n; i++) {
				int zz = (int) (Math.random() * 100 + 1);
				bw.write(Integer.toString(zz)); //
				bw.newLine();
			}
			bw.flush();
			bw.close();
		}catch(IOException e) {
			System.out.println("Fehler beim Bearbeiten der Datei!");
		}
		
		
	}

}
