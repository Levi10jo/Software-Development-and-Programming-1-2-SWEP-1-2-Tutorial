package AB8;

public class Testprogramm {
	public static void main(String[] args) {
		Hochschulangehoeriger ha = new Hochschulangehoeriger();
		Professor professor = new Professor();
		Student student = new Student();
		
		
		//Ein Objekt kann als Instanz seiner eigenen Klasse oder als Instanz einer seiner 
		//Oberklassen (Elternklassen/Schnittstellen) behandelt werden. (-> Polymorphismus)
		
		Hochschulangehoeriger hochschulangehoerigen = new Professor();
		Hochschulangehoeriger hochschulangehoerigen2 = new Student();
		System.out.println(hochschulangehoerigen.sageEtwas());
	}

}
