package AB11_BTeil;

public class Testprogramm {
	public static void main(String[] args) {
		A a1 = new A();
		B b1 = null;
		
		
		
		
		
		try {
			for(int i = 0; i < 11; i++) {
				if(i == 5) {
					b1 = new B();
					a1.addB(b1);
				}else {
					a1.addB(new B());
				}
			}
			
		} catch (NoMoreRemotesException e) {
//			e.printStackTrace();
			System.out.println(e.getMessage());
		}
		
		System.out.println(a1);
		System.out.println("Lösche " + b1);
		System.out.println(a1.removeB(b1));
		System.out.println(a1);
	}

}
