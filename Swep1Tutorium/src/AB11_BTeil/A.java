package AB11_BTeil;


//Instanz: A a1 = new A();   B b1 = new B();

public class A {
	private B[] remotes = new B[10];
	
	
	public void addB(B newB) throws NoMoreRemotesException{
		for(int i = 0; i < remotes.length; i++) {
			if(remotes[i] == null) {
				remotes[i] = newB;
			}
		}
		
		throw new NoMoreRemotesException(newB);	
	}
	
	public boolean removeB(B oldB) {   //A a1 = new A();   ... B b1 = new B(); ... a1.removeB(b1)
		for(int i = 0; i < remotes.length; i++) {
			if(remotes[i] == oldB) {
				remotes[i] = null;
				return true;
			}
		}
		
		return false;
		
	}
	
	public String toString() {
		StringBuilder sb = new StringBuilder("A mit den folgenden B's:\n");
		for(B b1 : remotes) {
			sb.append(b1).append("\n");
		}
		
		return sb.toString();
	}
}
