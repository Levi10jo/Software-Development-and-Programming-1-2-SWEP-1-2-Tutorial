package AB2;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class UeberweisungTest {

	private Konto k1, k2;
	private Einzelueberweisung e;
	private Sammelueberweisung s;

	@BeforeEach
	void init() {
		k1 = new Konto("12", 100);
		k2 = new Konto("13", 300);
		e = new Einzelueberweisung(k2, k1, 100);
		s = new Sammelueberweisung();
		Einzelueberweisung e_test1 = new Einzelueberweisung(k2, k1, 30);
		Einzelueberweisung e_test2 = new Einzelueberweisung(k2, k1, 60);
		s.hinzufuegen(e_test1);
		s.hinzufuegen(e_test2);
	}

	@Test
	void buchenEinzelueberweisung() {
		e.buchen();
		assertEquals(400, k2.getKontoStand());
		assertEquals(0, k1.getKontoStand());
	}

	@Test
	void buchenSammelueberweisung() {
		s.buchen();
		assertEquals(390, k2.getKontoStand());
		assertEquals(10, k1.getKontoStand());
	}
}