package AB11_BTeil;

public class NoMoreRemotesException extends Exception{
	private Object remote;
	
	public NoMoreRemotesException(Object r) {
		super();
		remote = r;
	}
	
	public String getMessage() {
		return "Fehler, Objekt " + remote + " konnte nicht hinzugefügt werden!";
	}
}


//falls man eine eigene Exception Klasse machen möchte:
//public class Name extends Exception{
//		public Name(String message){
//			super(message);
//		}
//}